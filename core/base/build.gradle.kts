plugins {
    alias(libs.plugins.android.library)
    alias(libs.plugins.kotlin.android)
    alias(libs.plugins.parcelize)
}

android {
    namespace = "com.example.test_task.core.base"
    compileSdk = 36

    defaultConfig {
        minSdk = 24
    }

    compileOptions {
        sourceCompatibility = JavaVersion.VERSION_11
        targetCompatibility = JavaVersion.VERSION_11
    }
    kotlinOptions {
        jvmTarget = "11"
    }
    buildFeatures {
        // Базовый модуль без UI
    }
}

dependencies {
    implementation(libs.decompose.core)
    implementation(libs.decompose.jetpack)

    implementation(libs.androidx.ui)
}

