pluginManagement {
    repositories {
        google {
            content {
                includeGroupByRegex("com\\.android.*")
                includeGroupByRegex("com\\.google.*")
                includeGroupByRegex("androidx.*")
            }
        }
        mavenCentral()
        gradlePluginPortal()
    }
}
dependencyResolutionManagement {
    repositoriesMode.set(RepositoriesMode.FAIL_ON_PROJECT_REPOS)
    repositories {
        google()
        mavenCentral()
    }
}

rootProject.name = "AndroidNavigation"
include(":app")
include(":core")
include(":fr-transactions")
include(":nav-basic")
include(":nav-basic-first")
include(":nav-basic-safeargs")
include(":nav-basic-cycle")
include(":nav-basic-crash")
include(":nav-bottom")
include(":nav-drawer")
include(":nav-tabs")
// nav-stack reads the Navigation 2.8 API (getCurrentBackStack) and is not built on this branch.
include(":nav-deeplink")
