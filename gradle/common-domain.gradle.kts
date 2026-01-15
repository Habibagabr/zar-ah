// Common config for pure Kotlin (domain) modules
// as in the domain we write pure kotlin no need for any android component
apply(plugin = "org.jetbrains.kotlin.jvm")

dependencies {
    implementation(libs.coroutines.core)
}
