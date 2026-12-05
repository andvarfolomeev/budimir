import org.jetbrains.kotlin.gradle.plugin.mpp.KotlinNativeTarget

plugins {
    kotlin("multiplatform") version "2.5.0"
}

repositories {
    mavenCentral()
}

kotlin {
    macosArm64()    // on macOS
    // linuxArm64() // on Linux
    // mingwX64()   // on Windows

    targets.withType<KotlinNativeTarget>().configureEach {
        binaries {
            executable()
        }
    }
}

tasks.withType<Wrapper> {
    gradleVersion = "9.8.1"
    distributionType = Wrapper.DistributionType.BIN
}
