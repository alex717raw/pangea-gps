plugins {
    alias(libs.plugins.kotlinMultiplatform)
    alias(libs.plugins.androidKotlinMultiplatformLibrary)
}

kotlin {
    explicitApi()
    jvmToolchain(21)

    jvm()
    iosArm64()
    iosSimulatorArm64()

    android {
        namespace = "org.pangeagps.foundation"
        compileSdk = 36
        // Технический минимум библиотеки без платформенных API; продуктовый minSdk
        // приложения утверждается владельцем отдельно.
        minSdk = 24

        withHostTest {}
    }

    sourceSets {
        commonTest.dependencies {
            implementation(libs.kotlin.test)
        }
    }
}
