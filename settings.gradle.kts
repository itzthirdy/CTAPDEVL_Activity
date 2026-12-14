pluginManagement {
    repositories {
        google {
            content {
                includeGroupByRegex("com\\.android.*")
                includeGroupByRegex("com\\.google.*")
                includeGroupByRegex("androidx.*")
            }
        }
        mavenCentral()
        gradlePluginPortal()
    }
}
plugins {
    id("org.gradle.toolchains.foojay-resolver-convention") version "1.0.0"
}
dependencyResolutionManagement {
    repositoriesMode.set(RepositoriesMode.FAIL_ON_PROJECT_REPOS)
    repositories {
        google()
        mavenCentral()
    }
}

rootProject.name = "Application_Development"
include(":Act1_AboutMe:app")
include(":Act2_Debugging:app")
include(":Act3_ViewsAndParameters:app")
include(":Act4_Linear_Layout:app")
include(":Act5_Other_UI_Layouts:app")
include(":Act6_Explicit_and_Implicit_Intents:app")
