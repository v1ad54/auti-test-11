val allureVersion: String by project
val assertjCoreVersion: String by project
val jacksonCoreVersion: String by project
val jacksonDatabindVersion: String by project
val junitVersion: String by project
val lombokVersion: String by project
val ownerVersion: String by project
val restAssuredVersion: String by project
val selenideVersion: String by project
val seleniumVersion: String by project

plugins {
    id("java")
}

group = "ru.v1ad54"
version = "1.0-SNAPSHOT"

repositories {
    mavenCentral()
}

dependencies {
    testImplementation(platform("org.junit:junit-bom:${junitVersion}"))
    testImplementation("org.junit.jupiter:junit-jupiter")
    testRuntimeOnly("org.junit.platform:junit-platform-launcher")

    implementation("org.aeonbits.owner:owner:${ownerVersion}")
}

tasks.test {
    useJUnitPlatform()
}