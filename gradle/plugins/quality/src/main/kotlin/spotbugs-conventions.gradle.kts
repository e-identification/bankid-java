plugins {
    id("java-library")
    id("com.github.spotbugs")
}

spotbugs {
    toolVersion = "4.10.5"

    tasks.spotbugsMain {
        reports.create("html") {
            enabled = true
            setStylesheet("fancy-hist.xsl")
        }
    }
}

tasks.register("spotbugs") {
    description = "Run SpotBugs analysis on both main and test classes"
    group = "code-quality"

    dependsOn(tasks.named("spotbugsMain").get())
    dependsOn(tasks.named("spotbugsTest").get())
}