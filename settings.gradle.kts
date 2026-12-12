rootProject.name = "mytop-trust"

pluginManagement {
    repositories {
        gradlePluginPortal()
        mavenCentral()
    }
}

dependencyResolutionManagement {
    repositories {
        mavenCentral()
    }
}

// Signatures, certificate chains, revocations, published keys and the key history (plain JVM).
include(":trust")
// A throwaway certificate authority for trust's tests (Java, test use only).
include(":testpki")
