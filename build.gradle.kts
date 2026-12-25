import net.ornithemc.ploceus.api.PloceusGradleExtensionApi

plugins {
    id("dev.kikugie.loom-back-compat")
    id("net.fabricmc.fabric-loom-remap") version "1.19-SNAPSHOT" apply false
    id("ploceus") version "1.17.4" apply false
}

val modid: String = sc.properties["mod.id"]
val modversion: String = sc.properties["mod.version"]
val mcversion: String = sc.current.version
val loaderversion: String = sc.properties["deps.fabric_loader"]
val oneconfigversion: String = sc.properties["deps.oneconfig"]
val isOrnithe = mcversion == "1.8.9"
val java = if (sc.current.parsed >= "26.1" || isOrnithe) 25 else 21
val ploceus = if (isOrnithe) {
    pluginManager.apply("net.fabricmc.fabric-loom-remap")
    pluginManager.apply("ploceus")
    configurations.configureEach { exclude(group = "org.lwjgl.lwjgl") }
    extensions.getByType<PloceusGradleExtensionApi>().apply { setIntermediaryGeneration(2) }
} else null

version = "$modversion+$mcversion"
base.archivesName = modid

repositories {
    mavenCentral()
    google()
    maven("https://maven.ornithemc.net/releases")
    maven("https://repo.polyfrost.org/releases")
    maven("https://central.sonatype.com/repository/maven-snapshots") { content { includeGroup("net.kyori") } }
    maven("https://maven.terraformersmc.com/") { content { includeGroup("com.terraformersmc") } }
    maven("https://api.modrinth.com/maven") { content { includeGroup("maven.modrinth") } }
    maven("https://maven.cloverclient.com/releases") { content { includeGroup("pl.tomgirl") } }
    maven("https://redirector.kotlinlang.org/maven/compose-dev") { content { includeGroup("org.jetbrains.skiko") } }
}

dependencies {
    minecraft("com.mojang:minecraft:$mcversion")

    if (isOrnithe) {
        mappings(ploceus!!.layeredMappings {
            mappings("net.ornithemc:feather-gen2:$mcversion+build.${sc.properties.get<String>("deps.feather_build")}:v2") {
                containsUnpick()
            }
        })
    } else if (sc.current.parsed >= "26.1") {
        loomx.applyMojangMappings()
    } else {
        @Suppress("UnstableApiUsage")
        mappings(loom.layered { officialMojangMappings() })
    }

    modImplementation("net.fabricmc:fabric-loader:$loaderversion")
    modImplementation("org.polyfrost.oneconfig:$mcversion-${if (isOrnithe) "ornithe" else "fabric"}:$oneconfigversion")
    sc.properties.getOrNull<String>("deps.fabric_api")?.let { modImplementation("net.fabricmc.fabric-api:fabric-api:$it") }
}

loom {
    fabricModJsonPath = rootProject.file("src/main/resources/fabric.mod.json")

    runConfigs.all {
        preferGradleTask = true
        runDirectory = rootProject.file("run")
    }
    runConfigs.remove(runConfigs["server"])
}

java {
    toolchain.languageVersion = JavaLanguageVersion.of(java)
}

tasks {
    withType<JavaCompile>().configureEach {
        options.release = java
    }

    processResources {
        val props = mapOf(
            "version" to modversion,
            "minecraft" to sc.properties.get<String>("mod.mc_compat"),
            "loader" to loaderversion,
            "oneconfig" to oneconfigversion,
            // elytra came after 1.8.9, EquipmentLayerRenderer with 1.21.2
            "version_mixins" to buildString {
                if (sc.current.parsed >= "1.21.11") append("\n        \"EquipmentLayerMixin\",")
                append(if (isOrnithe) "\n        \"ArgentumMixin\"," else "\n        \"WingsLayerMixin\",")
            },
        )
        inputs.properties(props)
        filesMatching(listOf("fabric.mod.json", "clearlyarmored.mixins.json")) { expand(props) }
    }

    jar {
        from(rootProject.file("LICENSE"))
    }

    register<Copy>("buildAndCollect") {
        group = "build"
        description = "Builds the jar and copies it to build/libs/"
        from(loomx.modJar.flatMap { it.archiveFile })
        into(rootProject.layout.buildDirectory.dir("libs"))
    }
}

apply(from = rootProject.file("gradle/checks.gradle"))
