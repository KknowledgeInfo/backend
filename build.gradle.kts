plugins {
    id("org.springframework.boot") version "3.2.6"
    id("io.spring.dependency-management") version "1.1.3"
    id("java")
}

group = "org.smartweb"
version = "1.0-SNAPSHOT"
java.sourceCompatibility = JavaVersion.VERSION_17

repositories {
    mavenCentral()
}

dependencies {
    implementation("org.springframework.boot:spring-boot-starter-web")
    implementation("org.springframework.boot:spring-boot-starter-data-jpa")
    implementation("org.springframework.boot:spring-boot-starter-validation")
    implementation("org.springframework.boot:spring-boot-starter-actuator")

    // Springdoc OpenAPI UI for Swagger
    implementation("org.springdoc:springdoc-openapi-starter-webmvc-ui:2.1.0")

    runtimeOnly("com.h2database:h2")

    // Optional: Lombok to reduce boilerplate (you can remove if you prefer explicit getters/setters)
    compileOnly("org.projectlombok:lombok:1.18.28")
    annotationProcessor("org.projectlombok:lombok:1.18.28")

    testImplementation(platform("org.junit:junit-bom:5.10.0"))
    testImplementation("org.junit.jupiter:junit-jupiter")
    testImplementation("org.springframework.boot:spring-boot-starter-test")

    // Karate BDD (JUnit5 integration) - basic inclusion for feature tests
    testImplementation("com.intuit.karate:karate-junit5:1.3.0")
}

tasks.test {
    useJUnitPlatform()
    // Exclude Karate JUnit5 runner from the default test task to avoid ANTLR/runtime incompatibility during regular build.
    // Karate feature tests can be executed separately if needed.
    exclude("**/*Karate*.class", "**/*KarateTests.*")
}