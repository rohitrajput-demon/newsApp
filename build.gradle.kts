// Top-level build.gradle.kts
plugins {
    alias(libs.plugins.android.application) apply false
    alias(libs.plugins.kotlin.android) apply false
}

// THIS BLOCK IS THE ONLY ONE THAT FINALLY WORKS IN NOVEMBER 2025
buildscript {
    dependencies {
        // Forces correct JavaPoet into Hilt Gradle plugin classpath (fixes hiltAggregateDepsDebug)
        classpath("com.squareup:javapoet:1.13.0")
    }
}

// Global substitution — replaces the old 1.8.0 even in isolated workers
allprojects {
    configurations.all {
        resolutionStrategy.eachDependency {
            if (requested.group == "com.squareup" && requested.name == "javapoet") {
                useVersion("1.13.0")
                because("Hilt 2.52 requires JavaPoet ≥1.10 where canonicalName() is a method")
            }
        }
    }
}