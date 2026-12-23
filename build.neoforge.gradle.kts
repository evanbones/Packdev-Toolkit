plugins {
    id("net.neoforged.moddev")
    id("me.modmuss50.mod-publish-plugin")
    id("maven-publish")
}

val minecraft = stonecutter.current.version
val mcVersion = prop("deps.minecraft")
val loader = "neoforge"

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

neoForge {
    version = prop("deps.neoforge")

    if (since26) accessTransformers.from(rootProject.file("src/main/overlays/26.x/META-INF/accesstransformer.cfg"))

    if (!since26) parchment {
        minecraftVersion = minecraft
        mappingsVersion = prop("deps.parchment")
    }

    runs {
        configureEach {
            systemProperty("neoforge.enabledGameTestNamespaces", prop("mod.id"))
            ideName = "NeoForge ${name.replaceFirstChar(Char::uppercase)} ($minecraft)"
        }
        register("client") {
            client()
        }
        register("server") {
            server()
        }
    }

    mods {
        register(prop("mod.id")) {
            sourceSet(sourceSets["main"])
        }
    }
}

dependencies {
    compileOnly("org.jetbrains:annotations:26.0.2-1")

    implementation("maven.modrinth:yacl:${prop("deps.yacl")}-neoforge")
    compileOnly("maven.modrinth:item-descriptions:${prop("deps.item_descriptions")}-neoforge")

    if (hasProperty("deps.emi")) {
        compileOnly("dev.emi:emi-neoforge:${prop("deps.emi")}")
        runtimeOnly("dev.emi:emi-neoforge:${prop("deps.emi")}")
    }
    if (hasProperty("deps.rrv")) {
        compileOnly("cc.cassian.rrv:reliable-recipe-viewer-neoforge:${prop("deps.rrv")}")
        runtimeOnly("cc.cassian.rrv:reliable-recipe-viewer-neoforge:${prop("deps.rrv")}")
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
            "minecraft_version" to mcVersion,
            "minecraft_version_range" to prop("mod.mc_dep_forgelike"),
            "neoforge_version" to prop("deps.neoforge"),
            "neoforge_loader_version_range" to prop("deps.neoforge_loader_version_range"),
            "mod_name" to prop("mod.name"),
            "mod_author" to prop("mod.author"),
            "mod_id" to prop("mod.id"),
            "license" to prop("mod.license"),
            "description" to prop("mod.description"),
            "credits" to prop("mod.credits"),
            "java_version" to javaVer,
            "pack_format" to prop("mod.pack_format"),
            "pack_min_format" to (project.findProperty("mod.pack_min_format") ?: prop("mod.pack_format")),
            "logo_key" to if (stonecutter.eval(minecraft, ">=26.2")) "iconFile" else "logoFile",
            "yacl_version" to prop("deps.yacl").substringBefore('+'),
            "recipe_viewer" to if (since26) "rrv" else "emi",
            "recipe_viewer_version" to prop(if (since26) "deps.rrv" else "deps.emi").substringBefore('+'),
            "version_mixins" to versionMixins,
        )
        inputs.properties(props)

        filesMatching(listOf("pack.mcmeta", "META-INF/neoforge.mods.toml", "*.mixins.json")) {
            expand(props)
        }

        exclude("fabric.mod.json", "*.accesswidener")
    }

    named("createMinecraftArtifacts") {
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
        from(jar.map { it.archiveFile })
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
    file = tasks.jar.flatMap { it.archiveFile }
    changelog = provider { rootProject.file("CHANGELOG-LATEST.md").readText() }
    type = STABLE
    version = "${project.version}-$minecraft-$loader"
    displayName = "${prop("mod.name")} NeoForge $minecraft - ${project.version}"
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
