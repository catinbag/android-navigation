plugins {
    alias(libs.plugins.androidApplication)
}

// Reserve copy of stage 1 (the first transition, fixed heading in details).
// Same namespace as nav-basic so the package and the class names stay as in the slides;
// only the applicationId differs so both apps install side by side.
android {
    namespace = "org.demo.fragments.navbasic"
    compileSdk = 33

    defaultConfig {
        applicationId = "org.demo.fragments.navbasic.first"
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
