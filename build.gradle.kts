plugins {
    kotlin("jvm") version "2.3.0"
    application
}

repositories { mavenCentral() }

java {
    sourceCompatibility = JavaVersion.VERSION_21
    targetCompatibility = JavaVersion.VERSION_21
}

kotlin {
    compilerOptions {
        jvmTarget.set(org.jetbrains.kotlin.gradle.dsl.JvmTarget.JVM_21)
    }
}

application { mainClass.set("MainKt") }

tasks.named<JavaExec>("run") {
    standardInput = System.`in`
}
