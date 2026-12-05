plugins {
    id("java-library")
    id("checkstyle")
}

checkstyle {
    toolVersion = "14.5.0"
    isIgnoreFailures = true
    maxWarnings = 0
}

tasks.register("checkstyle") {
    description = "Run Checkstyle analysis on both main and test classes"
    group = "code-quality"

    dependsOn(tasks.named("checkstyleMain").get())
    dependsOn(tasks.named("checkstyleTest").get())
}