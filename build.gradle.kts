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

}

tasks.test {
    useJUnitPlatform()
}

tasks.register<Test>("TestSmoke") {
    group = "my_test_tasks"
    description = "Запускает smoke-тесты API и UI в обоих модулях."

    // Берем тестовые классы и classpath из api-tests и ui-tests
    val apiTestSourceSet = project(":api-tests").the<SourceSetContainer>()["test"]
    val uiTestSourceSet = project(":ui-tests").the<SourceSetContainer>()["test"]

    testClassesDirs = files(
        apiTestSourceSet.output.classesDirs,
        uiTestSourceSet.output.classesDirs
    )
    classpath = files(
        apiTestSourceSet.runtimeClasspath,
        uiTestSourceSet.runtimeClasspath
    )

    // Будут запускаться тесты с smoke-тэгами
    useJUnitPlatform {
        includeTags("TestSmokeApi", "TestSmokeUi")
    }

    // Стандартные выводы внутри тестов направляем в консоль
    testLogging {
        showStandardStreams = true
    }

    // Чтобы тесты всегда прогонялись заново, иначе не запускаются уже пройденные тесты
    outputs.upToDateWhen { false }

}