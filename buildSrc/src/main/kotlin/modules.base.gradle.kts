plugins {
  id("io.freefair.lombok")
  id("io.spring.dependency-management")
  id("java")
}

group = "com.github.eteroad"

java {
  sourceCompatibility = JavaVersion.VERSION_1_8
  targetCompatibility = JavaVersion.VERSION_1_8
}

repositories {
  mavenCentral()
}

val libs = extensions.getByType(VersionCatalogsExtension::class.java).named("libs")

dependencyManagement {
  imports {
    val version = libs.findVersion("spring-boot").get()
    mavenBom("org.springframework.boot:spring-boot-dependencies:$version")
  }
}

dependencies {
  implementation(libs.findLibrary("spring-context").get())
  testImplementation(libs.findLibrary("spring-boot-starter-test").get())
}

tasks.withType<Test> {
  useJUnitPlatform()
}