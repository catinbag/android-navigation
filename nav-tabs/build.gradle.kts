plugins {
    alias(libs.plugins.androidApplication)
}

// Reserve demo 7.R4.1: two pages inside the details screen.
// ViewPager2 + FragmentStateAdapter, TabLayoutMediator binds the tabs. One destination in the stack.
android {
    namespace = "org.demo.fragments.navtabs"
    compileSdk = 33

    defaultConfig {
        applicationId = "org.demo.fragments.navtabs"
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
    implementation(libs.viewpager2)
}
