plugins {
    kotlin("jvm") version "2.2.10"
}

group = "momosetkn"
version = "1.0-SNAPSHOT"

repositories {
    mavenCentral()
}

dependencies {
    implementation("com.github.mygreen:xlsmapper:2.3")

    implementation("org.slf4j:slf4j-api:2.0.17")
    implementation("org.slf4j:slf4j-simple:2.0.17")


    runtimeOnly("org.apache.logging.log4j:log4j-core:2.23.1")

    runtimeOnly("commons-logging:commons-logging:1.2")
    testImplementation(kotlin("test"))
}

tasks.test {
    useJUnitPlatform()
}
kotlin {
    jvmToolchain(17)
}
