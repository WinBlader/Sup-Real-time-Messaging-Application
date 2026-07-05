plugins {
    alias(libs.plugins.android.application)
    alias(libs.plugins.kotlin.android)
    alias(libs.plugins.kotlin.compose)
    alias(libs.plugins.kotlin.serialization)
    alias(libs.plugins.ksp)
    alias(libs.plugins.hilt)
    alias(libs.plugins.google.gms.google.services)
}
android {
    namespace = "com.sup.sup"

    compileSdk = 34

    defaultConfig {
        applicationId = "com.sup.sup"
        minSdk = 26
        targetSdk = 34

        versionCode = 1
        versionName = "1.0"

        testInstrumentationRunner = "androidx.test.runner.AndroidJUnitRunner"
    }

    buildTypes {
        release {
            isMinifyEnabled = false

            proguardFiles(
                getDefaultProguardFile("proguard-android-optimize.txt"),
                "proguard-rules.pro"
            )
        }
    }

    compileOptions {
        sourceCompatibility = JavaVersion.VERSION_11
        targetCompatibility = JavaVersion.VERSION_11
    }

    buildFeatures {
        compose = true
    }
}

kotlin {
    compilerOptions {
        jvmTarget.set(org.jetbrains.kotlin.gradle.dsl.JvmTarget.JVM_11)
    }
}
dependencies {

    // =========================
    // Android Core
    // =========================
    implementation(libs.androidx.core.ktx)
    implementation(libs.androidx.lifecycle.runtime.ktx)

    // =========================
    // Jetpack Compose
    // =========================
    implementation(libs.androidx.activity.compose)

    // Compose BOM (manages Compose library versions)
    implementation(platform(libs.androidx.compose.bom))

    implementation(libs.androidx.compose.ui)
    implementation(libs.androidx.compose.ui.graphics)
    implementation(libs.androidx.compose.ui.tooling.preview)
    implementation(libs.androidx.compose.material3)

    // Material Icons for Compose
    implementation("androidx.compose.material:material-icons-extended")

    // =========================
    // Navigation
    // =========================
    implementation(libs.androidx.navigation.compose)

    // =========================
    // Kotlin Serialization
    // =========================
    implementation(libs.kotlinx.serialization.json)

    // =========================
    // Room Database
    // =========================
    implementation(libs.androidx.room.runtime)
    implementation(libs.androidx.room.ktx)
    implementation(platform(libs.firebase.bom))
    implementation(libs.firebase.auth)
    implementation(libs.firebase.database)

    // Room Annotation Processor (KSP)
    ksp(libs.androidx.room.compiler)

    // =========================
    // Hilt Dependency Injection
    // =========================
    implementation(libs.hilt.android)

    // Hilt Annotation Processor (KSP)
    ksp(libs.hilt.compiler)

    // Hilt support for Jetpack Compose ViewModels
    implementation(libs.androidx.hilt.navigation.compose)

    // =========================
    // Unit Testing
    // =========================
    testImplementation(libs.junit)

    // =========================
    // Android Instrumentation Testing
    // =========================
    androidTestImplementation(libs.androidx.junit)
    androidTestImplementation(libs.androidx.espresso.core)

    // Compose Testing
    androidTestImplementation(platform(libs.androidx.compose.bom))
    androidTestImplementation(libs.androidx.compose.ui.test.junit4)

    // =========================
    // Debug Only
    // =========================
    debugImplementation(libs.androidx.compose.ui.tooling)
    debugImplementation(libs.androidx.compose.ui.test.manifest)

    implementation("io.coil-kt:coil-compose:2.7.0")
}