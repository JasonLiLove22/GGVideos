# 🎬 GGVideo - 您的私人视频分享平台

GGVideo 是一个从零开始构建的轻量级全栈视频分享平台。它拥有现代化的“流光溢彩（Ambilight）”播放器界面，支持用户注册登录、视频上传、以及实时的评论互动功能。
网址：http://121.41.74.173:8080/

![GGVideo Screenshot](https://via.placeholder.com/800x400?text=GGVideo+Screenshot)

## ✨ 功能特性

*   **🎥 沉浸式播放体验**: 独家定制的播放器，背景具备“流光溢彩”效果，能随视频内容实时律动。
*   **🚀 视频上传**: 支持上传视频文件，并可自定义封面图、标题和简介。
*   **🔒 完整的用户系统**: 包含注册、登录、个人主页管理（修改头像、昵称、密码）。
*   **💬 互动评论区**: 视频右侧设有实时评论区，支持查看发布者信息。
*   **🔍 智能搜索**: 支持通过视频标题、简介或上传者昵称进行模糊搜索。
*   **📱 响应式设计**: 基于 Bootstrap 5 开发，完美适配桌面端和移动端。

## 🛠 技术栈

*   **后端**: Java 17, Spring Boot 3, Spring Data JPA, Spring Security
*   **数据库**: MySQL 8.0
*   **前端**: HTML5, CSS3, JavaScript (原生), Bootstrap 5
*   **部署**: Linux (CentOS/Ubuntu), Nginx (可选)

## 🚀 快速开始

### 环境要求
*   Java 17+
*   MySQL 数据库

### 安装步骤

1.  **克隆项目**
    ```bash
    git clone https://github.com/JasonLiLove22/GGVideos.git
    ```

2.  **配置数据库**
    修改 `src/main/resources/application.properties` 文件：
    ```properties
    spring.datasource.url=jdbc:mysql://localhost:3306/ggvideo
    spring.datasource.username=root
    spring.datasource.password=您的数据库密码
    ```

3.  **运行项目**
    ```bash
    mvn spring-boot:run
    ```
    启动后访问：`http://localhost:8080`

## 📦 服务器部署 (Linux)

1.  **打包 JAR 文件**
    ```bash
    mvn clean package
    ```

2.  **上传到服务器**
    ```bash
    scp target/GGVideo-0.0.1-SNAPSHOT.jar root@您的服务器IP:/root/
    ```

3.  **后台运行** (包含内存限制和路径配置)
    ```bash
    nohup java -Xms256m -Xmx512m -jar /root/GGVideo-0.0.1-SNAPSHOT.jar --ggvideo.upload-path=/root/ggvideo_uploads/ > log.txt 2>&1 &
    ```

## 🐛 "生产环境之路" - 踩坑与解决方案

开发 GGVideo 不仅仅是写代码，更是解决实际问题的过程。以下是我在开发过程中遇到的主要挑战及解决方案：

### 1. "403 Forbidden" 的噩梦
*   **问题**: 引入 Spring Security 后，即使配置了 `.permitAll()`，所有的 POST 请求（如注册、上传）依然被拦截。
*   **原因**: 默认开启的 CSRF 防护机制，以及浏览器缓存了旧的 Session Cookie 导致验证混乱。
*   **解决**: 在 API 接口层禁用 CSRF，并在测试工具中使用 `# @no-cookie-jar` 确保请求纯净。

### 2. "413 Payload Too Large" 上传失败
*   **问题**: 上传稍大一点的视频就会秒败。
*   **原因**: Spring Boot 默认限制文件上传大小为 1MB。
*   **解决**: 在 `application.properties` 中配置 `spring.servlet.multipart.max-file-size=1024MB`。

### 3. Windows 与 Linux 的路径差异
*   **问题**: 代码中最初写死了 `D:/ggvideo_uploads/`，导致在 Linux 服务器上运行时找不到路径报错。
*   **解决**: 重构代码，使用 `@Value("${ggvideo.upload-path}")` 读取配置，并在部署脚本中通过命令行参数动态传入 Linux 路径。

### 4. 服务器内存溢出 (OOM)
*   **问题**: 应用启动后不久，服务器 SSH 连接断开，系统卡死。
*   **原因**: Java 进程占用了过多内存，导致小内存服务器（2G）资源耗尽。
*   **解决**: 启动时添加 JVM 参数 `-Xms256m -Xmx512m`，严格限制 Java 堆内存的使用。

### 5. 前端状态管理
*   **问题**: 在不使用复杂前端框架（如 Vue/React）的情况下，如何保持用户的登录状态？
*   **解决**: 利用浏览器原生的 `localStorage` 存储用户信息，配合 JavaScript 动态控制 DOM 元素的显示与隐藏，实现了一个轻量级的单页应用体验。

---

**Enjoy GGVideo!** 🎬
