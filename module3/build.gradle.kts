plugins {
  id("modules.lib")
}

version = "1.0.0"

dependencies {
  implementation(project(":module2"))
}