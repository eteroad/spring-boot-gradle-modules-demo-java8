plugins {
  id("io.freefair.lombok") version "8.11"
  id("io.spring.dependency-management") version "1.0.15.RELEASE"
  id("java")
}


group = "com.github.eteroad"
version = "0.0.1-SNAPSHOT"

java {
  sourceCompatibility = JavaVersion.VERSION_1_8
  targetCompatibility = JavaVersion.VERSION_1_8
}

repositories {
  mavenCentral()
}

dependencyManagement {
  imports {
    mavenBom("org.springframework.boot:spring-boot-dependencies:2.7.18")
  }
}

dependencies {
  implementation(project(":module1"))

  implementation("org.springframework:spring-context")
  implementation("org.springframework.boot:spring-boot-autoconfigure")
  testImplementation("org.springframework.boot:spring-boot-starter-test")
}

tasks.withType<Test> {
  useJUnitPlatform()
}