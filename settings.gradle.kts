pluginManagement {
    repositories {
        google()
        mavenCentral()
        gradlePluginPortal()
    }
}
dependencyResolutionManagement {
    repositoriesMode.set(RepositoriesMode.FAIL_ON_PROJECT_REPOS)
    repositories {
        google()
        mavenCentral()
    }
}
rootProject.name = "Zar'ah_application"
include(":app")
include(":core-ui")
include(":feature-splash")
include(":feature-auth")
include(":feature-auth:ui")
include(":feature-auth:data")
include(":feature-auth:domain")
include(":feature-home")
include(":feature-home:ui")
include(":feature-home:data")
include(":feature-home:domain")
include(":core-sync")
include(":feature-home:domain-di")
include(":feature-camera")
include(":feature-camera:domain")
include(":feature-camera:ui")
include(":feature-camera:camera-domain-di")
include(":user-db")
include(":user-db:data")
include(":user-db:domain")
include(":core-domain")
include(":core-data")
include(":feature-cart")
include(":feature-cart:ui")
include(":user-db:domain-di")
include(":user-db-module")
include(":user-db-usecases-module")
include(":feature-session-manager")
include(":feature-session-manager:data")
include(":feature-session-manager:domain")
include(":feature-session-manager:domain-di")
