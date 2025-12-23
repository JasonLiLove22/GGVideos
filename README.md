# 🎬 GGVideo - Your Private Video Platform

GGVideo is a lightweight, full-stack video sharing platform built from scratch. It features a modern "Ambilight" player interface, user authentication, video uploading, and a real-time comment system.

![GGVideo Screenshot](https://via.placeholder.com/800x400?text=GGVideo+Screenshot)

## ✨ Features

*   **🎥 Immersive Playback**: Custom-built player with dynamic "Ambilight" background effects that sync with video content.
*   **🚀 Video Upload**: Support for uploading videos with custom covers, titles, and descriptions.
*   **🔒 User System**: Complete registration, login, and profile management (Avatar, Username, Password).
*   **💬 Interactive Comments**: Real-time commenting system displayed alongside the video player.
*   **🔍 Smart Search**: Search videos by title, description, or uploader username.
*   **📱 Responsive Design**: Fully responsive UI built with Bootstrap 5, works great on mobile and desktop.

## 🛠 Tech Stack

*   **Backend**: Java 17, Spring Boot 3, Spring Data JPA, Spring Security
*   **Database**: MySQL 8.0
*   **Frontend**: HTML5, CSS3, JavaScript (Vanilla), Bootstrap 5
*   **Deployment**: Linux (CentOS/Ubuntu), Nginx (Optional)

## 🚀 Quick Start

### Prerequisites
*   Java 17+
*   MySQL Database

### Installation

1.  **Clone the repo**
    ```bash
    git clone https://github.com/YOUR_USERNAME/GGVideo.git
    ```

2.  **Configure Database**
    Update `src/main/resources/application.properties`:
    ```properties
    spring.datasource.url=jdbc:mysql://localhost:3306/ggvideo
    spring.datasource.username=root
    spring.datasource.password=YOUR_PASSWORD
    ```

3.  **Run the Application**
    ```bash
    mvn spring-boot:run
    ```
    Access the site at: `http://localhost:8080`

## 📦 Deployment (Linux Server)

1.  **Package the JAR**
    ```bash
    mvn clean package
    ```

2.  **Upload to Server**
    ```bash
    scp target/GGVideo-0.0.1-SNAPSHOT.jar root@YOUR_SERVER_IP:/root/
    ```

3.  **Run in Background** (With memory limits to prevent OOM)
    ```bash
    nohup java -Xms256m -Xmx512m -jar /root/GGVideo-0.0.1-SNAPSHOT.jar --ggvideo.upload-path=/root/ggvideo_uploads/ > log.txt 2>&1 &
    ```

## 🐛 "The Road to Production" - Challenges & Solutions (踩坑记录)

Building GGVideo wasn't just about writing code; it was about solving real-world problems. Here are the key challenges I faced:

### 1. The "403 Forbidden" Nightmare
*   **Problem**: After adding Spring Security, all my POST requests (Upload, Login) were blocked with 403 errors, even though I configured `.permitAll()`.
*   **Cause**: It turned out to be a mix of CSRF protection (enabled by default) and strict path matching. Also, the browser was sending old session cookies that confused the server.
*   **Solution**: Disabled CSRF for API endpoints and used `# @no-cookie-jar` in testing tools to ensure clean requests.

### 2. The "413 Payload Too Large"
*   **Problem**: Uploading videos failed instantly.
*   **Cause**: Spring Boot has a default 1MB file size limit.
*   **Solution**: Configured `spring.servlet.multipart.max-file-size=1024MB` in `application.properties`.

### 3. Windows vs. Linux File Paths
*   **Problem**: The code used `D:/ggvideo_uploads/` which worked fine locally but crashed on the Linux server (no D: drive!).
*   **Solution**: Refactored the code to read the upload path from `application.properties` (`@Value("${ggvideo.upload-path}")`) and passed the Linux path as a command-line argument during deployment.

### 4. Server Crash (OOM)
*   **Problem**: The server would become unresponsive (SSH disconnected) shortly after starting the app.
*   **Cause**: Java tried to grab more memory than my small cloud server had available.
*   **Solution**: Added `-Xms256m -Xmx512m` flags to limit Java's memory usage.

### 5. Frontend "State" Management
*   **Problem**: How to keep the user logged in without a complex session backend?
*   **Solution**: Implemented a lightweight client-side session using `localStorage`. The frontend remembers the user object and updates the UI accordingly. Simple and effective for this scale.

---

**Enjoy GGVideo!** 🎬
