    plugins {
        alias(libs.plugins.android.library)
        alias(libs.plugins.kotlin.android)
        alias(libs.plugins.kotlin.compose)
        alias(libs.plugins.kotlin.kapt)
        alias(libs.plugins.kotlin.serialization)
    }


android {
    namespace = "com.habiba.core.ui"
    compileSdk = 36
    defaultConfig { minSdk = 25 }

    buildFeatures { compose = true }

    compileOptions {
        sourceCompatibility = JavaVersion.VERSION_11
        targetCompatibility = JavaVersion.VERSION_11
    }
    kotlinOptions { jvmTarget = "11" }
}

dependencies {
    api(platform(libs.androidx.compose.bom))
    api(libs.androidx.ui)
    api(libs.androidx.material3)
    api(libs.androidx.activity.compose)
    api(libs.coroutines.android)
    api(libs.coroutines.core)

    api(libs.androidx.lifecycle.runtime.ktx)
    api(libs.lifecycle.viewmodel)
    api(libs.navigation.compose)

    api(libs.hilt.navigation.compose)

    api(libs.androidx.ui.tooling.preview)
    debugApi(libs.androidx.ui.tooling)
    implementation(project(":feature-session-manager"))
    api("io.coil-kt:coil-compose:2.7.0")



}
