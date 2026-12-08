import xyz.jpenilla.resourcefactory.bukkit.BukkitPluginYaml

plugins {
    id("java")
    id("io.papermc.paperweight.userdev") version "2.0.0-beta.19"
    id("xyz.jpenilla.resource-factory-bukkit-convention") version "1.3.0"
}

group = "ru.mnsvn"
version = "0.0"

repositories {
    mavenCentral()
}

dependencies {
    paperweight.paperDevBundle("1.21.11-R0.1-SNAPSHOT")
}

tasks {
    compileJava {
        options.encoding = Charsets.UTF_8.name()
        options.release = 21
    }
}

bukkitPluginYaml {
    main = "ru.mnsvn.hideeveryone.HideEveryone"
    load = BukkitPluginYaml.PluginLoadOrder.STARTUP
    authors.add("mnsvn")
    apiVersion = "1.21.11"
}