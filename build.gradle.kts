import org.jetbrains.kotlin.gradle.dsl.KotlinJvmProjectExtension
import org.jetbrains.kotlin.gradle.tasks.KotlinCompile

plugins {
    kotlin("jvm") version "2.2.21"
}

repositories {
    mavenCentral()
}

val pklCodegen by configurations.creating {
    isCanBeConsumed = false
    isCanBeResolved = true
}

dependencies {
    pklCodegen("org.pkl-lang:pkl-codegen-kotlin:0.33.1")
}

val generatedPklKotlin = layout.buildDirectory.dir("generated/pkl/kotlin")

kotlin {
    explicitApi()
}

extensions.configure<KotlinJvmProjectExtension> {
    sourceSets.named("main") {
        kotlin.srcDir(generatedPklKotlin)
    }
}

val generatePklKotlin by tasks.registering(JavaExec::class) {
    group = "code generation"
    description = "Generates Kotlin sources using the official Pkl Kotlin code generator."

    classpath = pklCodegen
    mainClass.set("org.pkl.codegen.kotlin.Main")

    val outputDirectory = generatedPklKotlin.get().asFile
    outputs.dir(outputDirectory)

    doFirst {
        outputDirectory.mkdirs()
    }

    args(
        "--output-dir",
        outputDirectory.absolutePath,
        layout.projectDirectory.file("src/main/pkl/AppConfig.pkl").asFile.absolutePath,
        layout.projectDirectory.file("src/main/pkl/Details.pkl").asFile.absolutePath,
    )
}

tasks.withType<KotlinCompile>().configureEach {
    dependsOn(generatePklKotlin)
}
