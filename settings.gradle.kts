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
dependencyResolutionManagement {
    repositoriesMode.set(RepositoriesMode.FAIL_ON_PROJECT_REPOS)
    repositories {
        google()
        mavenCentral()
    }
    versionCatalogs {
        // Force JavaPoet 1.13.0 for the whole project (fixes Hilt 2.52 + KSP issue)
        maybeCreate("libs").apply {
            // This forces every single javapoet dependency to 1.13.0
            val javapoet = version("javapoet", "1.13.0")
            library("javapoet", "com.squareup", "javapoet").versionRef(javapoet)
        }
    }
}

gradle.allprojects {
    configurations.all {
        resolutionStrategy {
            force("com.squareup:javapoet:1.13.0")
        }
    }
}

rootProject.name = "MyDummyApplication"
include(":app")
 