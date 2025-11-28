plugins {
  `kotlin-dsl`
}

repositories {
  mavenCentral()
  gradlePluginPortal()
}

dependencies {
  implementation(plugin(libs.plugins.lombok))
  implementation(plugin(libs.plugins.dependency.management))
  implementation(plugin(libs.plugins.spring.boot))
}

fun plugin(plugin: Provider<PluginDependency>) =
  plugin.map { "${it.pluginId}:${it.pluginId}.gradle.plugin:${it.version}" }