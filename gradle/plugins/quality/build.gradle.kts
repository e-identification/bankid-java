plugins {
    `kotlin-dsl`
    `kotlin-dsl-precompiled-script-plugins`
}

repositories {
    google()
    mavenCentral()
    gradlePluginPortal()
}

dependencies {
    implementation("com.github.spotbugs.snom:spotbugs-gradle-plugin:6.5.15")
    implementation("net.ltgt.gradle:gradle-errorprone-plugin:5.2.0")
    implementation("net.ltgt.gradle:gradle-nullaway-plugin:3.3.0")
}