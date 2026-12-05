import net.ltgt.gradle.errorprone.errorprone

plugins {
    id("java-library")
    id("net.ltgt.errorprone")
    id("net.ltgt.nullaway")
}

dependencies {
    errorprone("com.google.errorprone:error_prone_core:2.53.0")
    errorprone("com.uber.nullaway:nullaway:0.14.4")
}

// Disable error prone by default
tasks.withType<JavaCompile>().configureEach {
    options.errorprone.enabled = false
}

tasks.register("errorProne", JavaCompile::class) {
    val main = sourceSets.main.get()

    options.isFork = true
    options.isIncremental = true
    options.annotationProcessorPath = configurations.annotationProcessor.get()
    options.compilerArgs.addAll(arrayOf("-Werror"))

    source = main.java
    classpath = main.compileClasspath
    destinationDirectory.set(layout.buildDirectory.dir("classes/errorprone"))
    outputs.upToDateWhen() { false }

    options.errorprone {
        enabled = true
        disableWarningsInGeneratedCode = true
        ignoreUnknownCheckNames = false
        allErrorsAsWarnings = false
        errorproneArgs = listOf("-Xep:MissingSummary:OFF", "-Xlint:deprecation")

        nullaway {
            error()
            annotatedPackages.add("dev.eidentification.bankid")
        }
    }
}


tasks.named("check").get().dependsOn("errorProne")