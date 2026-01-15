// Common config for lightweight Android libraries (no Room/Retrofit/Compose)
apply(plugin = "com.android.library")
apply(plugin = "org.jetbrains.kotlin.android")
apply(plugin = "com.google.dagger.hilt.android")
apply(plugin = "org.jetbrains.kotlin.kapt")

android {
    compileSdk = 36
    defaultConfig { minSdk = 25 }
}

dependencies {
    implementation(libs.coroutines.android)
    implementation(libs.hilt.android)
    kapt(libs.hilt.compiler)
}

kapt { correctErrorTypes = true }
