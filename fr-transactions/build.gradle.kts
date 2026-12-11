plugins {
    alias(libs.plugins.androidApplication)
}

// Module 0: the old navigation from lecture 6 — manual FragmentManager transactions.
// No Navigation dependency here: the comparison with nav-basic is the point of the demo.
android {
    namespace = "org.demo.fragments.frtransactions"
    compileSdk = 33

    defaultConfig {
        applicationId = "org.demo.fragments.frtransactions"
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
}
