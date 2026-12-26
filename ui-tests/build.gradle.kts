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
    id("io.qameta.allure") version "3.2.0"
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

    implementation("com.fasterxml.jackson.core:jackson-core:${jacksonCoreVersion}")
    implementation("com.fasterxml.jackson.core:jackson-databind:${jacksonDatabindVersion}")
    implementation("io.rest-assured:rest-assured:${restAssuredVersion}")
    implementation("org.assertj:assertj-core:${assertjCoreVersion}")
    implementation("org.seleniumhq.selenium:selenium-java:${seleniumVersion}")
    implementation("com.codeborne:selenide:${selenideVersion}")

    implementation(project(":api-tests"))
    implementation(project(":common"))

    compileOnly("org.projectlombok:lombok:${lombokVersion}")
    annotationProcessor("org.projectlombok:lombok:${lombokVersion}")

    testCompileOnly("org.projectlombok:lombok:${lombokVersion}")
    testAnnotationProcessor("org.projectlombok:lombok:${lombokVersion}")

    implementation("org.aeonbits.owner:owner:${ownerVersion}")

    implementation(platform("io.qameta.allure:allure-bom:${allureVersion}"))
    implementation("io.qameta.allure:allure-selenide")
    implementation("io.qameta.allure:allure-rest-assured")
}

tasks.test {
    useJUnitPlatform()

    // Стандартные выводы внутри тестов направляем в консоль
    testLogging {
        showStandardStreams = true
    }

}

tasks.register<Test>("TestUI") {
    group = "my_test_tasks"
    description = "Задача запускает тесты UI."

    // Стандартные выводы внутри тестов направляем в консоль
    testLogging {
        showStandardStreams = true
    }

    useJUnitPlatform {
        includeTags("TestUI")
    }

    // Чтобы тесты всегда прогонялись заново, иначе не запускаются уже пройденные тесты
    outputs.upToDateWhen { false }

    // Зададим пути к тестовым и связанным классам
    val testSourceSet = sourceSets.test.get()
    testClassesDirs = testSourceSet.output.classesDirs
    classpath = testSourceSet.runtimeClasspath

}

tasks.register<Test>("TestSmokeUI") {
    group = "my_test_tasks"
    description = "Задача запускает smoke тесты UI."

    // Стандартные выводы внутри тестов направляем в консоль
    testLogging {
        showStandardStreams = true
    }

    useJUnitPlatform {
        includeTags("TestSmokeUI")
    }

    // Чтобы тесты всегда прогонялись заново, иначе не запускаются уже пройденные тесты
    outputs.upToDateWhen { false }

    // Зададим пути к тестовым и связанным классам
    val testSourceSet = sourceSets.test.get()
    testClassesDirs = testSourceSet.output.classesDirs
    classpath = testSourceSet.runtimeClasspath

}
