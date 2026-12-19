import org.jetbrains.kotlin.gradle.dsl.JvmTarget

plugins {
    java
    kotlin("jvm")
    id("idea")
    id("net.fabricmc.fabric-loom")
}

repositories {
    maven("https://maven.teamresourceful.com/repository/maven-public/")
    maven("https://pkgs.dev.azure.com/djtheredstoner/DevAuth/_packaging/public/maven/v1")
    mavenLocal()
}


dependencies {
    "minecraft"("com.mojang:minecraft:26.3")

    implementation(testLibs.fabricLoader)
    implementation(testLibs.fabricApi)
    runtimeOnly(testLibs.fabricApi)

    implementation(testLibs.fabricKt)
    runtimeOnly(testLibs.fabricKt)

    implementation(testLibs.resourcefulconfig)
    runtimeOnly(testLibs.resourcefulconfig)

    implementation(project(":common"))
}

loom {
    runs {
        getByName("client") {
            property("devauth.configDir", rootProject.file(".devauth").absolutePath)
        }
    }
}

tasks {
    processResources {
        val props = mapOf(
            "version" to project.version,
            "loader_version" to testLibs.versions.fabricLoader.get(),
            "minecraft_version" to testLibs.versions.minecraft.get()
        )
        inputs.properties(props)

        filesMatching("fabric.mod.json") {
            expand(props)
        }
    }

    jar {
        from("LICENSE")
    }

    compileKotlin {
        compilerOptions {
            jvmTarget = JvmTarget.JVM_25
        }
    }

}

java {
    withSourcesJar()
}

idea {
    module {
        excludeDirs.add(file("run"))
    }
}