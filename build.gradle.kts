plugins {
    alias(libs.plugins.kotlin.jvm)
}

repositories {
    mavenCentral()
}

dependencies {
    testImplementation("org.jetbrains.kotlin:kotlin-test-junit5")
    testImplementation(libs.junit.jupiter.engine)
    testRuntimeOnly("org.junit.platform:junit-platform-launcher")

    testImplementation("org.junit.jupiter:junit-jupiter-api:5.6.2")
    testImplementation("org.junit.jupiter:junit-jupiter-params:5.6.2")
    testImplementation("org.junit.jupiter:junit-jupiter-engine:5.6.2")
}

kotlin {
    jvmToolchain(21)
    target {
        withSourcesJar()
    }
}

tasks.test {
    useJUnitPlatform()

    doLast {
        logger.debug("finished testing in ${project.displayName}")
        Thread.sleep(10_000)
    }
}
