plugins {
    alias(libs.plugins.androidApplication)
}

// Demo: the loop "list → details → reviews → list".
// Ships with the plain action_reviews_to_list: it adds a second list to the stack.
// The fix: add app:popUpTo and popUpToInclusive to that action.
android {
    namespace = "org.demo.fragments.navbasic"
    compileSdk = 34

    defaultConfig {
        applicationId = "org.demo.fragments.navbasic.cycle"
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
