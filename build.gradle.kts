plugins { id("com.android.application"); id("org.jetbrains.kotlin.android") }

android {
    namespace = "com.ethiocampus.academy"
    compileSdk = 35
    defaultConfig { applicationId = "com.ethiocampus.academy"; minSdk = 23; targetSdk = 35; versionCode = 5; versionName = "1.4" }
}
