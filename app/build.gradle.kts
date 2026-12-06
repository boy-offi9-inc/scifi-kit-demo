plugins {
    id("com.android.application")
    id("org.jetbrains.kotlin.android")
}

android {
    namespace = "com.boyoffi9.scifikitdemo"
    compileSdk = 34

    defaultConfig {
        applicationId = "com.boyoffi9.scifikitdemo"
        minSdk = 21
        targetSdk = 34
        versionCode = 10
        versionName = "0.8.1"
    }

    buildFeatures {
        compose = true
    }
    composeOptions {
        kotlinCompilerExtensionVersion = "1.5.14"
    }

    compileOptions {
        sourceCompatibility = JavaVersion.VERSION_17
        targetCompatibility = JavaVersion.VERSION_17
    }
    kotlinOptions {
        jvmTarget = "17"
    }

    // Deterministic signing: CI decodes the committed-once keystore from repo
    // secrets, so every release is signed with the SAME key and updates
    // install over previous versions (ephemeral debug keystores made each
    // release a signature mismatch). Local debug builds keep the debug key.
    signingConfigs {
        create("release") {
            val ksPath = System.getenv("SCIFIKIT_KEYSTORE") ?: ""
            val ksPass = System.getenv("SCIFIKIT_KS_PASS") ?: ""
            if (ksPath.isNotEmpty() && ksPass.isNotEmpty() && file(ksPath).exists()) {
                storeFile = file(ksPath)
                storePassword = ksPass
                keyAlias = System.getenv("SCIFIKIT_KEY_ALIAS") ?: "scifikit-demo"
                keyPassword = ksPass
            }
        }
    }
    buildTypes {
        release {
            isMinifyEnabled = false
            val ksPath = System.getenv("SCIFIKIT_KEYSTORE") ?: ""
            if (ksPath.isNotEmpty() && file(ksPath).exists()) {
                signingConfig = signingConfigs.getByName("release")
            }
        }
    }
}

dependencies {
    implementation("com.github.boy-offi9-inc:scifi-ui-kit:v0.17.1")
    implementation("androidx.core:core-ktx:1.13.1")
    implementation("androidx.activity:activity-compose:1.9.0")

    // The library keeps Compose compileOnly, so the demo brings its own.
    implementation(platform("androidx.compose:compose-bom:2024.06.00"))
    implementation("androidx.compose.ui:ui")
    implementation("androidx.compose.foundation:foundation")
}
