plugins {
    id("dev.kikugie.stonecutter")
    id("net.neoforged.moddev") version "2.0.147" apply false
    id("me.modmuss50.mod-publish-plugin") version "2.2.0" apply false
}

stonecutter active "1.21.1-neoforge"

stonecutter parameters {
    val version = node.metadata.version
    val loader = node.metadata.project.substringAfterLast('-')
    constants.match(loader, "fabric", "neoforge")

    fun rename(from: String, to: String) = listOf("\\b$from\\b", to, "\\b$to\\b", from)
    replacements {
        regex(eval(version, ">=26.1")) {
            for ((a, b) in listOf(
                "ResourceLocation" to "Identifier",
                "ResourceLocationArgument" to "IdentifierArgument",
                "GuiGraphics" to "GuiGraphicsExtractor",
                "ClientCommandManager" to "ClientCommands",
            )) {
                val (p1, r1, p2, r2) = rename(a, b)
                replace(p1, r1, p2, r2)
            }
        }
        string(eval(version, ">=26.1")) {
            replace("net.minecraft.Util;", "net.minecraft.util.Util;")
            replace("keybinding.v1.KeyBindingHelper", "keymapping.v1.KeyMappingHelper")
            replace("KeyBindingHelper.registerKeyBinding(", "KeyMappingHelper.registerKeyMapping(")
            replace("guiGraphics.drawString(", "guiGraphics.text(")
            replace("guiGraphics.drawCenteredString(", "guiGraphics.centeredText(")
            replace("registryKey.location()", "registryKey.identifier()")
            replace("key().location()", "key().identifier()")
            replace("ResourceKey::location", "ResourceKey::identifier")
            replace("Registries.ITEM.location()", "Registries.ITEM.identifier()")
            replace("Registries.BLOCK.location()", "Registries.BLOCK.identifier()")
            replace("Registries.ENTITY_TYPE.location()", "Registries.ENTITY_TYPE.identifier()")
            replace("Registries.FLUID.location()", "Registries.FLUID.identifier()")
        }
    }
}

stonecutter tasks {
    order("publishModrinth")
    order("publishCurseforge")
}

for (version in stonecutter.versions.map { it.version }.distinct()) tasks.register("publish$version") {
    group = "publishing"
    dependsOn(stonecutter.tasks.named("publishMods") { metadata.version == version })
}
