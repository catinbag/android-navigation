plugins {
    alias(libs.plugins.androidApplication)
}

// Extra demo: deep links as the whole topic. Two URI templates in one graph,
// the programmatic entry navigate(Uri) from the list screen.
android {
    namespace = "org.demo.fragments.navdeeplink"
    compileSdk = 33

    defaultConfig {
        applicationId = "org.demo.fragments.navdeeplink"
        minSdk = 26
        targetSdk = 33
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
