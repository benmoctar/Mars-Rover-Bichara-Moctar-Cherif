plugins {
    id("java")
    id("application")
    id("jacoco")
}

group = "fr.univ_amu.m1info"
version = "1.0-SNAPSHOT"

repositories {
    mavenCentral()
}

java {

    toolchain {
        languageVersion.set(JavaLanguageVersion.of(21))
    }
}

dependencies {
    implementation("com.fasterxml.jackson.dataformat:jackson-dataformat-yaml:2.20.0")

    testImplementation(platform("org.junit:junit-bom:5.10.0"))
    testImplementation("org.junit.jupiter:junit-jupiter")
    testRuntimeOnly("org.junit.platform:junit-platform-launcher")

    testImplementation("org.assertj:assertj-core:3.27.3")
}
tasks.named<Test>("test") {
    useJUnitPlatform()
    finalizedBy("jacocoTestReport") // génère le rapport après les tests
}

tasks.named<JacocoReport>("jacocoTestReport") {
    dependsOn("test")
    reports {
        xml.required.set(true)
        html.required.set(true)
        csv.required.set(false)
    }
}
tasks.test {
    useJUnitPlatform()
}

application {

    mainClass.set("fr.univ_amu.m1info.Main")
}
