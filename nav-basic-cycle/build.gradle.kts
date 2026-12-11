plugins {
    alias(libs.plugins.androidApplication)
}

// Reserve demo 5.R1.1–5.R1.3: the loop "list → details → reviews → list".
// Ships with the plain action_reviews_to_list: it adds a second list to the stack.
// In class the instructor adds app:popUpTo and popUpToInclusive (frame 5.R1.2).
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
