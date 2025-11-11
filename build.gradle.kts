plugins {
    id("java")
    id("com.diffplug.spotless") version "6.23.0"
}

group = "com.example"
version = "1.0-SNAPSHOT"

repositories {
    mavenCentral()
}

spotless {
    java {
        target("src/**/*.java")
        googleJavaFormat("1.17.0")
    }
}

dependencies {
    implementation("org.seleniumhq.selenium:selenium-java:4.25.0")
    implementation("org.testng:testng:7.10.2")
    implementation("io.github.bonigarcia:webdrivermanager:6.1.0")
    implementation("com.google.code.gson:gson:2.10.1")
    implementation("io.rest-assured:rest-assured:5.4.0")
}

tasks.test {
    useTestNG() {
        suites("src/test/resources/testng.xml")
    }
    val groups: String? = project.findProperty("groups") as String?
    if (!groups.isNullOrBlank()) {
        systemProperty("groups", groups)
    }
    testLogging {
        events("passed", "skipped", "failed")
    }
}
