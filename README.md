# Spring Boot Modular Chain

这是一个基于 Gradle (Kotlin DSL) 构建的 Spring Boot 多模块示例项目。它演示了如何在多模块架构中实现依赖传递、自动配置（Auto-configuration）以及跨模块的属性占位符解析。

## 📁 项目结构

项目包含三个模块，形成了一个线性的依赖链：

*   **module1**: 基础模块。
    *   定义了基础的 Service 和 Component。
    *   包含属性 `module1.property`。
*   **module2**: 依赖于 `module1`。
    *   通过自动配置注入 `module1` 的 Bean。
    *   属性 `module2.property` 引用了 `module1.property` 的值。
*   **module3**: 依赖于 `module2` (传递依赖 `module1`)。
    *   作为应用入口或测试模块。
    *   属性 `module3.property` 引用了 `module2.property` 的值，形成属性链。

依赖关系：`module3` -> `module2` -> `module1`

## ✨ 核心特性

1.  **Spring Boot 自动配置**: 使用 `META-INF/spring/org.springframework.boot.autoconfigure.AutoConfiguration.imports` 机制加载各模块配置。
2.  **跨模块 Bean 注入**: 演示了如何在下游模块的 AutoConfiguration 中注入上游模块的 Service 和 Component。
3.  **属性级联解析**: 演示了 Spring 的属性占位符在多模块间的解析能力。
    *   `module1`: `module1-value`
    *   `module2`: `${module1.property}/module2-value`
    *   `module3`: `${module2.property}/module3-value`
    *   **最终结果**: `module1-value/module2-value/module3-value`

## 🛠 技术栈

*   **语言**: Java 8
*   **构建工具**: Gradle 8.8 (Kotlin DSL)
*   **框架**: Spring Boot 2.7.18
*   **工具库**: Lombok

## 🚀 快速开始

### 环境要求
*   JDK 1.8+
*   Gradle (项目包含 Wrapper)

### 运行测试

该项目的主要逻辑验证在 `module3` 的单元测试中。你可以通过以下命令运行测试并查看输出：

```shell
gradlew :module3:test
```

#### 预期输出
在控制台输出中，你将看到属性被完整解析，以及各模块组件的打印信息：

```log
Module3Properties(property=module1-value/module2-value/module3-value)
com.github.eteroad.module3.component.Module3Component
com.github.eteroad.module3.service.Module3Service
Module2Properties(property=module1-value/module2-value)
com.github.eteroad.module2.component.Module2Component
com.github.eteroad.module2.service.Module2Service
Module1Properties(property=module1-value)
com.github.eteroad.module1.component.Module1Component
com.github.eteroad.module1.service.Module1Service
```