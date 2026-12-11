plugins {
    alias(libs.plugins.androidApplication)
    // Reserve demo 4.R1.1–4.R1.2: Safe Args generates Java classes from the graph.
    alias(libs.plugins.androidNavigationSafeargs)
}

// Reserve variant of the main demo: the movieId argument travels through the
// generated Directions and Args classes. Same namespace as nav-basic so the
// package stays as in the slides; only the applicationId differs.
android {
    namespace = "org.demo.fragments.navbasic"
    compileSdk = 34

    defaultConfig {
        applicationId = "org.demo.fragments.navbasic.safeargs"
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
