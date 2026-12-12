plugins {
    kotlin("jvm")
}

java {
    sourceCompatibility = JavaVersion.VERSION_17
    targetCompatibility = JavaVersion.VERSION_17
}

kotlin {
    compilerOptions {
        jvmTarget.set(org.jetbrains.kotlin.gradle.dsl.JvmTarget.JVM_17)
    }
}

dependencies {
    implementation("org.jetbrains.kotlinx:kotlinx-serialization-json:1.9.0")
    implementation("org.apache.commons:commons-compress:1.26.1")
    // commons-compress reads .xz through XZ for Java, an optional dependency it doesn't bring itself.
    implementation("org.tukaani:xz:1.9")
    implementation("org.bouncycastle:bcprov-jdk18on:1.78.1")
    testImplementation(project(":testpki"))
    // Android's provider, so the checks are tested under it too (ChainSignatureTest).
    testImplementation("org.conscrypt:conscrypt-openjdk-uber:2.5.2")
    testImplementation("junit:junit:4.13.2")
    testImplementation(kotlin("test-junit"))
}
