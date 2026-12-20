plugins {
    `kotlin-dsl`
}

repositories {
    mavenCentral()
    gradlePluginPortal()
}

dependencies {
    implementation(libs.bundles.boudicca.plugins)
    constraints {
        implementation(libs.guava) {
            because("OpenAPI Generator still depends on a vulnerable Guava release")
        }
    }
}

kotlin {
    jvmToolchain(21) // be careful to keep this in sync with the global build.gradle.kts
}
