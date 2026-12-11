plugins {
   java
   id("org.springframework.boot") version "4.2.0"
   id("io.spring.dependency-management") version "1.1.7"
}

group = "com.bargo"
version = "0.0.1-SNAPSHOT"
description = "Bargo"

java {
   toolchain {
      languageVersion = JavaLanguageVersion.of(25)
   }
}

repositories {
   mavenCentral()
}

extra["springModulithVersion"] = "2.2.0-M1"

dependencies {
   implementation("org.springframework.boot:spring-boot-starter-webmvc")
   implementation("org.springframework.boot:spring-boot-starter-flyway")
   runtimeOnly("org.flywaydb:flyway-database-postgresql")
   runtimeOnly("org.postgresql:postgresql")
   implementation("org.springframework.modulith:spring-modulith-starter-core")
   developmentOnly("org.springframework.boot:spring-boot-docker-compose")
   testImplementation("org.springframework.boot:spring-boot-starter-webmvc-test")
   testImplementation("org.springframework.modulith:spring-modulith-starter-test")
   testRuntimeOnly("org.junit.platform:junit-platform-launcher")
}

dependencyManagement {
   imports {
      mavenBom("org.springframework.modulith:spring-modulith-bom:${property("springModulithVersion")}")
   }
}

tasks.withType<Test> {
   useJUnitPlatform()
}
