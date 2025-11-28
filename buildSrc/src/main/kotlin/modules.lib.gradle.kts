plugins {
  id("modules.base")
  id("java-library")
}

val libs = extensions.getByType(VersionCatalogsExtension::class.java).named("libs")

dependencies {
  implementation(libs.findLibrary("spring-boot-autoconfigure").get())
}
