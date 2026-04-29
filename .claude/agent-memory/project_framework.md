---
name: project-framework
description: IntelliJ Platform Plugin 项目框架和版本信息
type: project
---

当前项目是基于 IntelliJ Platform Gradle Plugin 2.10.5 的 IDEA 插件。

## 技术栈
- Gradle: 9.0.0, Kotlin DSL (build.gradle.kts)
- IntelliJ Platform Gradle Plugin: 2.10.5 (org.jetbrains.intellij.platform)
- 目标 IDE: IntelliJ IDEA 2025.3.1, sinceBuild=253
- Kotlin: 2.2.20, JVM Target: 21
- UI: JetBrains Compose UI + Jewel 组件库
- 插件依赖: com.intellij.modules.compose

## 项目结构
- 主代码: src/main/kotlin/com/hw/plugin1/
- 插件描述: src/main/resources/META-INF/plugin.xml
- i18n: src/main/resources/messages/MyMessageBundle.properties
- 工具窗口工厂: MyToolWindowFactory, 注册为 toolWindow 扩展
- Compose Tab 通过 Jewel bridge 的 addComposeTab 添加

## Jewel 组件
- org.jetbrains.jewel.ui.component.Text
- org.jetbrains.jewel.ui.component.OutlinedButton
- org.jetbrains.jewel.bridge.addComposeTab
