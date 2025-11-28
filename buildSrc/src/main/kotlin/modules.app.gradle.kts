plugins {
  id("modules.base")
  id("org.springframework.boot")
}

val libs = extensions.getByType(VersionCatalogsExtension::class.java).named("libs")

dependencies {
  implementation(libs.findLibrary("spring-boot-starter").get())
}
