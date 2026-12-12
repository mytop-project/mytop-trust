plugins {
    kotlin("jvm") version "2.2.21" apply false
    // Every module's public API is a checked-in dump (<module>/api/<module>.api), the library's published spec;
    // apiCheck fails on any difference, and droidtop-platforms' library-spec job adds the version rule.
    id("org.jetbrains.kotlinx.binary-compatibility-validator") version "0.18.2"
}

subprojects {
    group = "dev.droidtop.lib.trust"
    version = rootProject.property("lib.version") as String
}

// testpki only builds test certificates for trust's tests; it isn't part of the library's interface.
apiValidation {
    ignoredProjects += "testpki"
}
