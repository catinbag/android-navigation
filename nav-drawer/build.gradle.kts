plugins {
    alias(libs.plugins.androidApplication)
}

// Demo: DrawerLayout with NavigationView.
// Top-level screens get the menu button, the details screen gets "Up".
android {
    namespace = "org.demo.fragments.navdrawer"
    compileSdk = 33

    defaultConfig {
        applicationId = "org.demo.fragments.navdrawer"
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
