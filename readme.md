# Mokepon — 回合制战斗游戏

基于 Java 和 JavaFX 开发的桌面游戏，包含角色选择、地图探索、
回合制战斗、技能与状态效果，以及战斗日志展示。

## 主要功能

- 角色选择与游戏界面切换
- 地图探索与移动
- 回合制战斗与技能选择
- 生命值、能量及战斗状态展示
- 致盲、眩晕、流血等状态效果
- 战斗日志与结果展示

## 技术栈

- Java 25
- JavaFX 25
- Gradle Wrapper
- JUnit Jupiter

## 环境要求

- 安装 JDK 25，并正确配置 JAVA_HOME。
- 首次构建需要网络连接，以下载 Gradle 和项目依赖。

JavaFX 依赖由 Gradle 配置，无需单独下载 JavaFX SDK。

## 构建与运行

在项目根目录执行以下命令。

### macOS / Linux

构建：

```bash
./gradlew build
```

运行：

```bash
./gradlew run
```

如果提示没有执行权限：

```bash
chmod +x gradlew
```

### Windows PowerShell

构建：

```powershell
.\gradlew.bat build
```

运行：

```powershell
.\gradlew.bat run
```

运行配置会自动传入 `data=mokepon.game`，请从项目根目录启动，
并保留 `assets/` 和 `mokepon.game`。

## 项目结构

```text
Project2/
├── src/main/java/       Java 源代码
├── assets/              游戏资源
├── mokepon.game         游戏数据文件
├── build.gradle.kts     构建、依赖与启动配置
├── settings.gradle.kts  Gradle 项目配置
├── gradle/wrapper/      Gradle Wrapper 文件
├── gradlew              macOS / Linux 构建入口
├── gradlew.bat          Windows 构建入口
└── readme.md            项目说明
```

## 相关项目

[Mokepon 玩家反馈 AI 分析工具](https://github.com/YuehanCUIII/Mokepon-Game-AI-Feedback-Analysis)

相关工具用于提取和分类玩家问卷中的文字回答，展示分类统计，
并导出 PDF 和 CSV。该工具目前使用模拟反馈数据进行验证，
不代表本游戏已完成真实玩家研究。

---

# English Edition

# Mokepon — A Turn-Based Battle Game

A desktop game developed with Java and JavaFX, featuring character
selection, map exploration, turn-based combat, skills, status effects,
and battle logs.

## Features

- Character selection and screen navigation
- Map exploration and movement
- Turn-based combat and skill selection
- Health, energy, and battle status displays
- Status effects including blindness, stun, and bleeding
- Battle logs and result displays

## Technology Stack

- Java 25
- JavaFX 25
- Gradle Wrapper
- JUnit Jupiter (test dependency)

## Requirements

- JDK 25 installed with JAVA_HOME configured correctly.
- An internet connection for the initial build to download Gradle
  and project dependencies.

JavaFX dependencies are configured through Gradle. A separate JavaFX
SDK installation is not required.

## Build and Run

Run the following commands from the project root directory.

### macOS / Linux

Build:

```bash
./gradlew build
```

Run:

```bash
./gradlew run
```

If execution permission is required:

```bash
chmod +x gradlew
```

### Windows PowerShell

Build:

```powershell
.\gradlew.bat build
```

Run:

```powershell
.\gradlew.bat run
```

The run configuration automatically passes `data=mokepon.game`.
Launch the game from the project root and retain both `assets/`
and `mokepon.game`.

## Project Structure

```text
Project2/
├── src/main/java/       Java source code
├── assets/              Game assets
├── mokepon.game         Game data file
├── build.gradle.kts     Build, dependency, and launch configuration
├── settings.gradle.kts  Gradle project configuration
├── gradle/wrapper/      Gradle Wrapper files
├── gradlew              macOS / Linux build entry point
├── gradlew.bat          Windows build entry point
└── readme.md            Project documentation
```

## Related Project

[Mokepon AI Feedback Analysis](https://github.com/YuehanCUIII/Mokepon-Game-AI-Feedback-Analysis)

A companion tool that extracts and classifies player questionnaire
responses, visualizes category statistics, and exports PDF and CSV
reports. It has been validated using simulated feedback and does not
represent completed research with real players of this game.