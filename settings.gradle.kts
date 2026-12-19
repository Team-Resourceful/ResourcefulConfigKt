enableFeaturePreview("TYPESAFE_PROJECT_ACCESSORS")

rootProject.name = "ResourcefulConfigKt"

pluginManagement {
    repositories {
        maven("https://maven.teamresourceful.com/repository/maven-private/")
        maven("https://maven.fabricmc.net/")
        maven("https://maven.architectury.dev/")
        maven("https://maven.teamresourceful.com/repository/maven-public/")
        gradlePluginPortal()
        mavenCentral()
    }
}

dependencyResolutionManagement {
    versionCatalogs {
        create("testLibs") {
            from(files("testProject/gradle/libs.versions.toml"))
        }
    }
}

include("testProject")
include("common")
include("fabric")
include("neoforge")