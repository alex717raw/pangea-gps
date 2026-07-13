plugins {
    alias(libs.plugins.kotlinMultiplatform)
    alias(libs.plugins.androidKotlinMultiplatformLibrary)
}

kotlin {
    explicitApi()
    jvmToolchain(21)

    jvm()

    listOf(
        iosArm64(),
        iosSimulatorArm64(),
    ).forEach { iosTarget ->
        iosTarget.binaries.framework {
            // Единый Objective-C-совместимый фреймворк общего ядра для оболочки SwiftUI
            // (архитектурный контракт, §3.3): coordinates + экспортируемый foundation.
            baseName = "GpsboxCore"
            isStatic = true
            export(project(":foundation"))
        }
    }

    android {
        namespace = "org.pangeagps.coordinates"
        compileSdk = 36
        // Технический минимум библиотеки без платформенных API; продуктовый minSdk
        // приложения утверждается владельцем отдельно.
        minSdk = 24

        withHostTest {}
    }

    sourceSets {
        commonMain.dependencies {
            api(project(":foundation"))
        }
        commonTest.dependencies {
            implementation(libs.kotlin.test)
        }
    }
}
