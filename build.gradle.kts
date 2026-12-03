import org.jetbrains.kotlin.gradle.dsl.KotlinJvmProjectExtension

plugins {
    kotlin("jvm") version "2.4.21" apply false
}

subprojects {
    apply(plugin = "org.jetbrains.kotlin.jvm")
    configure<KotlinJvmProjectExtension> {
        sourceSets["main"].kotlin.srcDir("src")
    }
    configure<JavaPluginExtension> {
        sourceSets["main"].java.srcDir("src")
        sourceSets["main"].resources.srcDir("src").include("**/*.txt")
    }
    if (name != "common") {
        dependencies { "implementation"(project(":common")) }
    }
}

tasks.wrapper {
    gradleVersion = "9.9.3"
}
