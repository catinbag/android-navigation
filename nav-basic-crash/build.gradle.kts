plugins {
    alias(libs.plugins.androidApplication)
}

// Reserve demo 8.2: the action belongs to the list. Calling it from the details
// throws IllegalArgumentException; the demo catches it and logs to Logcat.
android {
    namespace = "org.demo.fragments.navbasic"
    compileSdk = 34

    defaultConfig {
        applicationId = "org.demo.fragments.navbasic.crash"
        minSdk = 26
        targetSdk = 34
        versionCode = 1
        versionName = "1.0"
    }

    compileOptions {
        sourceCompatibility = JavaVersion.VERSION_1_8
        targetCompatibility = JavaVersion.VERSION_1_8
    }
}

dependencies {
    implementation(project(":core"))
    implementation(libs.appcompat)
    implementation(libs.material)
    implementation(libs.recyclerview)
    implementation(libs.fragment)
    implementation(libs.navigation.fragment)
    implementation(libs.navigation.ui)
}
