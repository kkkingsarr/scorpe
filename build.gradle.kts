plugins {
    id("com.android.application")
    id("org.jetbrains.kotlin.android")
}
android {
    namespace = "com.kingaim.pro"
    compileSdk = 35
    defaultConfig {
        applicationId = "com.kingaim.pro"
        minSdk = 26
        targetSdk = 28
        versionCode = 1
        versionName = "1.0.0"
    }
}
