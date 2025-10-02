pluginManagement {
    repositories {
        google()
        mavenCentral()
        gradlePluginPortal()
    }
}

dependencyResolutionManagement {
    repositoriesMode.set(RepositoriesMode.FAIL_ON_PROJECT_REPOS)
    repositories {
        google()
        mavenCentral()

        // --- ส่วนที่เพิ่มเข้ามา ---
        // เพิ่ม JitPack repository เพื่อให้ Gradle สามารถค้นหา
        // และดาวน์โหลด Library ที่โฮสต์อยู่บน GitHub ได้ เช่น PhotoView
        maven { url = uri("https://jitpack.io") }
        // -------------------------
    }
}

rootProject.name = "MyELearningApp"
include(":app")