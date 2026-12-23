plugins {
    id("dev.kikugie.loom-back-compat")
    id("me.modmuss50.mod-publish-plugin")
    id("maven-publish")
}

val minecraft = stonecutter.current.version
val mcVersion = prop("deps.minecraft")
val loader = "fabric"
val unobfuscated = loomx.isUnobfuscated

val versionMixins = (if (stonecutter.eval(minecraft, ">=26.1")) listOf("RenderSetupAccessor", "RenderTypeAccessor", "TextureBindingAccessor")
    else listOf("MaterialMixin", "RenderSystemMixin")).joinToString("") { ",\n    \"client.$it\"" }

fun prop(name: String) = project.property(name) as String

val since26 = stonecutter.eval(minecraft, ">=26.1")
if (since26) sourceSets.main { resources.srcDir(rootProject.file("src/main/overlays/26.x")) }

version = prop("mod.version")
group = prop("mod.group")
base.archivesName = "${prop("mod.id")}-$loader-$minecraft"

repositories {
    mavenCentral()
    exclusiveContent {
        forRepository { maven("https://maven.parchmentmc.org/") { name = "ParchmentMC" } }
        filter { includeGroup("org.parchmentmc.data") }
    }
    exclusiveContent {
        forRepository { maven("https://api.modrinth.com/maven") { name = "Modrinth" } }
        filter { includeGroup("maven.modrinth") }
    }
    maven("https://maven.quiltmc.org/repository/release/") {
        name = "Quilt"
        content { includeGroupAndSubgroups("org.quiltmc.parsers") }
    }
    maven("https://maven.terraformersmc.com/") { name = "TerraformersMC" }
    maven("https://maven.cassian.cc/") { name = "Cassian's Maven" }
}

dependencies {
    minecraft("com.mojang:minecraft:$mcVersion")
    if (!unobfuscated) mappings(loom.layered {
        officialMojangMappings()
        parchment("org.parchmentmc.data:parchment-$minecraft:${prop("deps.parchment")}@zip")
    })

    modImplementation("net.fabricmc:fabric-loader:${prop("deps.fabric_loader")}")
    modImplementation("net.fabricmc.fabric-api:fabric-api:${prop("deps.fabric_api")}")

    modImplementation("maven.modrinth:yacl:${prop("deps.yacl")}-fabric")
    for (parser in listOf("json", "gson")) {
        implementation("org.quiltmc.parsers:$parser:0.3.0")
        include("org.quiltmc.parsers:$parser:0.3.0")
    }
    modImplementation("com.terraformersmc:modmenu:${prop("deps.modmenu")}")
    modCompileOnly("maven.modrinth:item-descriptions:${prop("deps.item_descriptions")}-fabric")

    if (hasProperty("deps.emi")) {
        modCompileOnly("dev.emi:emi-fabric:${prop("deps.emi")}")
        modLocalRuntime("dev.emi:emi-fabric:${prop("deps.emi")}")
    }
    if (hasProperty("deps.rrv")) {
        modCompileOnly("cc.cassian.rrv:reliable-recipe-viewer-fabric:${prop("deps.rrv")}")
        modLocalRuntime("cc.cassian.rrv:reliable-recipe-viewer-fabric:${prop("deps.rrv")}")
    }

    compileOnly("org.jetbrains:annotations:26.0.2-1")
}

loom {
    if (since26) accessWidenerPath = rootProject.file("src/main/overlays/26.x/${prop("mod.id")}.accesswidener")

    runs {
        configureEach {
            ideConfigGenerated(true)
            runDir("runs/$name")
        }
    }
}

val javaVer = prop("deps.java_version").toInt()
java {
    toolchain.languageVersion = JavaLanguageVersion.of(javaVer)
    withSourcesJar()
}

tasks {
    withType<JavaCompile>().configureEach {
        options.encoding = "UTF-8"
        options.release = javaVer
    }

    processResources {
        val props = mapOf(
            "version" to project.version,
            "group" to project.group,
            "minecraft_version" to prop("mod.mc_dep_fabric"),
            "fabric_version" to prop("deps.fabric_api"),
            "fabric_loader_version" to prop("deps.fabric_loader"),
            "mod_name" to prop("mod.name"),
            "mod_author" to prop("mod.author"),
            "mod_id" to prop("mod.id"),
            "license" to prop("mod.license"),
            "description" to prop("mod.description"),
            "credits" to prop("mod.credits"),
            "java_version" to javaVer,
            "pack_format" to prop("mod.pack_format"),
            "pack_min_format" to (project.findProperty("mod.pack_min_format") ?: prop("mod.pack_format")),
            "yacl_version" to prop("deps.yacl").substringBefore('+'),
            "recipe_viewer" to if (since26) "rrv" else "emi",
            "access_widener" to if (since26) "\n  \"accessWidener\": \"${prop("mod.id")}.accesswidener\"," else "",
            "version_mixins" to versionMixins,
        )
        inputs.properties(props)

        filesMatching(listOf("pack.mcmeta", "fabric.mod.json", "*.mixins.json")) {
            expand(props)
        }

        exclude("META-INF/neoforge.mods.toml", "META-INF/accesstransformer.cfg")

        dependsOn("stonecutterGenerate")
    }

    jar {
        from(rootProject.file("LICENSE")) {
            rename { "${it}_${prop("mod.name")}" }
        }

        manifest.attributes(
            "Specification-Title" to prop("mod.name"),
            "Specification-Vendor" to prop("mod.author"),
            "Specification-Version" to archiveVersion,
            "Implementation-Title" to loader,
            "Implementation-Version" to archiveVersion,
            "Implementation-Vendor" to prop("mod.author"),
            "Built-On-Minecraft" to mcVersion,
        )
    }

    register<Copy>("buildAndCollect") {
        group = "build"
        from(loomx.modJar.map { it.archiveFile })
        into(rootProject.layout.buildDirectory.dir("libs/${project.version}"))
        dependsOn("build")
    }
}

publishing {
    publications {
        register<MavenPublication>("mavenJava") {
            artifactId = base.archivesName.get()
            from(components["java"])
        }
    }
    repositories {
        System.getenv("local_maven_url")?.let { maven(it) }
    }
}

publishMods {
    file = loomx.modJar.flatMap { it.archiveFile }
    changelog = provider { rootProject.file("CHANGELOG-LATEST.md").readText() }
    type = STABLE
    version = "${project.version}-$minecraft-$loader"
    displayName = "${prop("mod.name")} Fabric $minecraft - ${project.version}"
    modLoaders.add(loader)

    curseforge {
        accessToken = providers.environmentVariable("CURSEFORGE_TOKEN")
        projectId = prop("publish.curseforge")
        minecraftVersions.add(mcVersion)
        client = true
        server = true

        requires("yacl")
        optional("item-descriptions")
    }

    modrinth {
        accessToken = providers.environmentVariable("MODRINTH_TOKEN")
        projectId = prop("publish.modrinth")
        minecraftVersions.add(mcVersion)

        requires("yacl")
        optional("item-descriptions")
    }
}
