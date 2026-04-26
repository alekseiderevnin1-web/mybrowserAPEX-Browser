pluginManagement {
    repositories {
        google()
        mavenCentral()
        gradlePluginPortal()
    }
    dependencyResolutionManagement {
        repositoriesMode.set(RepositoriesMode.FAIL_ON_PROJECT_REPOS)
        repositories {
            google()
            mavenCentral()
        }
    }
}

dependencyResolutionManagement {
    repositoriesMode.set(RepositoriesMode.FAIL_ON_PROJECT_REPOS)
    repositories {
        google()
        mavenCentral()
    }
}

rootProject.name = "ApexBrowser"
include(":app")
include(":core")
include(":core:database")
include(":core:ui")
include(":browser-engine")
include(":ui-module")
include(":ai-module")
include(":data")
include(":domain")
include(":feature:bookmarks")
include(":feature:history")
include(":feature:tabs")
include(":feature:settings")
include(":feature:ai")
