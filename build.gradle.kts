plugins {
    id("com.android.application")
    id("org.jetbrains.kotlin.android")
}
android {
    namespace = "com.aicoach.freefire"
    compileSdk = 35
    defaultConfig {
        applicationId = "com.aicoach.freefire"
        minSdk = 26
        targetSdk = 35
        versionCode = 1
        versionName = "0.1.0"
    }
}
