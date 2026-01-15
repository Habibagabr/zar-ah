// Common config for DATA modules (Android Library + IO)
apply(plugin = "com.android.library")
apply(plugin = "org.jetbrains.kotlin.android")
apply(plugin = "com.google.dagger.hilt.android")
apply(plugin = "org.jetbrains.kotlin.kapt")

android {
    compileSdk = 36
    defaultConfig { minSdk = 25 }
    buildFeatures { buildConfig = true }
}

dependencies {
    implementation(libs.coroutines.core)
    implementation(libs.retrofit)
    implementation(libs.okhttp.logging)

    implementation(libs.room.runtime)
    implementation(libs.room.ktx)
    kapt(libs.room.compiler)

    implementation(libs.hilt.android)
    kapt(libs.hilt.compiler)
}

kapt { correctErrorTypes = true }
