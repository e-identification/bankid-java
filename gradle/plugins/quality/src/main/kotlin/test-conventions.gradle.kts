import org.gradle.api.tasks.testing.logging.TestExceptionFormat

plugins {
    id("java-library")
}

tasks.test {
    useJUnitPlatform()

    testLogging {
        showExceptions = true
        showCauses = true
        showStackTraces = true
        exceptionFormat = TestExceptionFormat.FULL
    }
}