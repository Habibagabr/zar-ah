plugins {
    alias(libs.plugins.android.application)
    alias(libs.plugins.kotlin.android)
    alias(libs.plugins.kotlin.compose)
    alias(libs.plugins.hilt)
    alias(libs.plugins.kotlin.kapt)
    alias(libs.plugins.kotlin.serialization)

}

android {
    namespace = "com.habiba.zarahapplication"
    compileSdk = 36

    defaultConfig {
        applicationId = "com.habiba.zarahapplication"
        minSdk = 25
        targetSdk = 36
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
    kotlinOptions { jvmTarget = "11" }
    buildFeatures { compose = true }
}

dependencies {
    implementation(libs.androidx.core.ktx)
    implementation(libs.androidx.lifecycle.runtime.ktx)
    implementation(libs.androidx.activity.compose)
    implementation(platform(libs.androidx.compose.bom))
    implementation(libs.androidx.ui)
    implementation(libs.androidx.ui.graphics)
    implementation(libs.androidx.ui.tooling.preview)
    implementation(libs.androidx.material3)

    implementation(libs.navigation.compose)
    implementation(libs.hilt.navigation.compose)

    implementation(libs.hilt.android)
    kapt(libs.hilt.compiler)

    implementation(libs.kotlinx.serialization.json)

    testImplementation(libs.junit)
    androidTestImplementation(libs.androidx.junit)
    androidTestImplementation(libs.androidx.espresso.core)
    androidTestImplementation(platform(libs.androidx.compose.bom))
    androidTestImplementation(libs.androidx.ui.test.junit4)
    debugImplementation(libs.androidx.ui.tooling)
    debugImplementation(libs.androidx.ui.test.manifest)
    implementation(project(":feature-splash"))
    implementation(project(":feature-auth"))
    implementation(project(":feature-auth:ui"))
    implementation(project(":feature-auth:domain"))
    implementation(project(":feature-auth:data"))
    implementation(project(":feature-home"))
    implementation(project(":feature-home:ui"))
    implementation(project(":core-ui"))
    implementation(project(":feature-home:data"))
    implementation(project(":feature-home:domain"))
    implementation(project(":feature-home:domain-di"))
    implementation(project(":feature-camera:ui"))
    implementation(project(":feature-camera:domain"))
    implementation(project(":feature-camera:camera-domain-di"))
    implementation(project(":core-sync"))
    implementation(project(":user-db"))
    implementation(project(":user-db:domain"))
    implementation(project(":user-db:data"))
    implementation(project(":feature-cart:ui"))
    implementation(project(":feature-session-manager:data"))
    implementation(project(":feature-session-manager:domain"))
    implementation(project(":user-db-usecases-module"))

    implementation(project(":user-db-module"))


    implementation("com.google.android.gms:play-services-location:21.3.0")


}

