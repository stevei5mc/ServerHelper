plugins {
    alias(libs.plugins.shadow)
}

repositories {
    maven("https://repo.waterdog.dev/main")
}

dependencies {
    api(project(":ServerHelper-Common"))
    compileOnly(libs.waterdogPE)
}

tasks{
    processResources {
        from("src/main/resources") { expand(
            "version" to project.version
        )}
    }
    shadowJar { archiveClassifier.set("") }
    testClasses  { enabled = false }
    test { enabled = false }
}