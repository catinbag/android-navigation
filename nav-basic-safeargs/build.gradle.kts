plugins {
    alias(libs.plugins.androidApplication)
    // Demo: Safe Args generates Java classes from the graph.
    alias(libs.plugins.androidNavigationSafeargs)
}

// Variant of the main demo: the movieId argument travels through the
// generated Directions and Args classes. Same namespace as nav-basic so the
// package matches the main demo; only the applicationId differs.
android {
    namespace = "org.demo.fragments.navbasic"
    compileSdk = 33

    defaultConfig {
        applicationId = "org.demo.fragments.navbasic.safeargs"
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
