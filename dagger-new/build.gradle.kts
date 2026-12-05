plugins {
    kotlin("jvm")
    kotlin("kapt")
    id("com.android.application") apply false
    application
}

repositories {
    mavenCentral()
}

dependencies {
    implementation("com.google.dagger:dagger:2.61")
    implementation("jakarta.inject:jakarta.inject-api:2.0.1")
    implementation("javax.inject:javax.inject:1")
    kapt("com.google.dagger:dagger-compiler:2.61")
}

application {
    mainClass.set("MainKt")
}

java {
    toolchain {
        languageVersion.set(JavaLanguageVersion.of(17))
    }
}

kotlin {
    compilerOptions {
        jvmTarget.set(org.jetbrains.kotlin.gradle.dsl.JvmTarget.JVM_17)
    }
}

sourceSets["main"].kotlin.srcDir("src")
