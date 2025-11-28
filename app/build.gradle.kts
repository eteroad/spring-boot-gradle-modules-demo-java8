plugins {
  id("modules.app")
}

version = "1.0.0"

dependencies {
  implementation(project(":module3"))

  implementation(libs.jackson)
}