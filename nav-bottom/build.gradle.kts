plugins {
    alias(libs.plugins.androidApplication)
}

// Reserve demo 7.R1.1–7.R1.2: BottomNavigationView with three sections.
// Menu item ids equal the nested graph ids; NavigationUI keeps a stack per section.
android {
    namespace = "org.demo.fragments.navbottom"
    compileSdk = 33

    defaultConfig {
        applicationId = "org.demo.fragments.navbottom"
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
