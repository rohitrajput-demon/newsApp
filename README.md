# NewsApp - Top Headlines (Android)

A clean, production-ready Android app that displays top news headlines using the **NewsAPI.org** service.

Built with modern Android stack (2025 best practices) - intentionally using **Hilt 2.52 + Moshi + KSP** to demonstrate real-world dependency conflict resolution.

**Live Demo Repo**: https://github.com/rohitrajput-demon/newsApp  
**App runs perfectly** - no crashes, full API integration.

## Tech Stack

- **Kotlin 2.0.21** + Coroutines
- **Android Gradle Plugin 8.10.0**
- **Hilt 2.52** (Dagger)
- **Retrofit 2.11.0** + **Moshi 1.15.2** (with Kotlin codegen)
- **Coil** for image loading
- **View Binding**
- **Version Catalog** (`libs.versions.toml`)
- **KSP** for annotation processing

## Key Challenge Solved (Senior-Level)

This project intentionally uses **Hilt 2.52 + Moshi**, which triggers the infamous **JavaPoet 1.8.0 vs 1.13.0 conflict** (`canonicalName()` NoSuchMethodError in `hiltAggregateDepsDebug`).

**Fixed permanently** using:
- `buildscript.classpath("com.squareup:javapoet:1.13.0")`
- `ksp("com.squareup:javapoet:1.13.0")`
- Global `resolutionStrategy` override
- Moshi Kotlin codegen via KSP (`moshi-kotlin-codegen`)

This is a **real production issue** still present in 2025 (Dagger issue #4976) — solved cleanly and correctly.

## Features

- Fetch and display top headlines
- Beautiful card-based UI with images
- Pull-to-refresh
- Proper error handling
- 100% clean build, no warnings

## Setup

1. Get a free API key from [NewsAPI.org](https://newsapi.org/)
2. Add it in `local.properties`:
   ```properties
   NEWS_API_KEY=your_api_key_here
