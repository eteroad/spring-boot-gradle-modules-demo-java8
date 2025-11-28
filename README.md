# Spring Boot 多模块示例

这是一个使用 Gradle (Kotlin DSL) 构建的 Spring Boot 多模块示例项目，展示了模块化工程中依赖管理、自动配置与属性传递的实践。

项目以清晰的模块边界组织代码，同时包含用于运行与构建的独立可执行模块：子模块负责功能实现，`app` 模块作为可启动的应用入口；`buildSrc` 与 `gradle/libs.versions.toml` 用于集中管理构建逻辑与依赖版本。

## 📁 项目结构概览

- `app`：可运行的应用模块，通常作为演示或集成入口（可使用 `bootRun` 启动）。
- `module1`：基础模块，提供共享的 Service/Component 和基础属性。
- `module2`：在 `module1` 之上构建的功能模块，演示跨模块依赖引用与自动配置。
- `module3`：整合层，依赖 `module2`（并通过传递依赖获得 `module1` 的能力），用于验证整体行为或作为演示入口。
- `buildSrc`：包含自定义的 Gradle 插件或构建相关代码，用于在构建期间提供可复用逻辑。
- `gradle/libs.versions.toml`：集中声明依赖版本，便于一致性管理与升级。

总体依赖关系示例：`app` -> `module3` -> `module2` -> `module1`。

## ✨ 核心特点

- **模块化组织**：将实现分散到多个职责明确的子模块，提升可维护性与单元化测试能力。
- **Spring Boot 自动配置与跨模块注入**：演示如何在 AutoConfiguration 中声明并消费来自上游模块的 Bean。
- **属性传递与占位符解析**：展示跨模块的属性引用与占位符替换，最终形成可验证的属性链。

## 🛠 技术栈

- **语言**: Java 8
- **构建工具**: Gradle (Kotlin DSL)
- **框架**: Spring Boot
- **其他**: Lombok

## 🚀 快速运行

### 前提

- 已安装 JDK 1.8+（项目也包含 Gradle Wrapper）

### 启动应用

你可以在项目根目录使用 Gradle Wrapper 启动 `app` 模块：

```shell
./gradlew :app:bootRun
```

#### 预期输出

在控制台中可以看到属性解析与各模块组件的打印信息（示例输出保留在 README 中的结果代码块）：

```log
{"property":"module1-value/module2-value/module3-value"}
com.github.eteroad.module3.component.Module3Component
com.github.eteroad.module3.service.Module3Service
Module2Properties(property=module1-value/module2-value)
com.github.eteroad.module2.component.Module2Component
com.github.eteroad.module2.service.Module2Service
Module1Properties(property=module1-value)
com.github.eteroad.module1.component.Module1Component
com.github.eteroad.module1.service.Module1Service
```
