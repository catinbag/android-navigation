plugins {
    alias(libs.plugins.androidApplication)
}

// Extra demo: the back stack made visible. The panel shows the fragments of the
// host, top first; popBackStack() in the details pops the stack from code.
android {
    namespace = "org.demo.fragments.navstack"
    compileSdk = 34

    defaultConfig {
        applicationId = "org.demo.fragments.navstack"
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
