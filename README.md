# 🚀 Servlet Basics with Embedded Tomcat

This project is my hands-on exploration of **Servlets** 🧠 and how they work under the hood using an **embedded Tomcat server** 🐱‍👓 — all written in pure **Java 21** ☕ with **Maven** as the build tool.

---

## 🌱 What I Learned

### 🧩 1. Understanding Servlets
- A **Servlet** is a Java class that handles HTTP requests and responses on the server.
- It runs inside a **Servlet container** (like Tomcat), which manages its lifecycle.
- Key methods:
    - `doGet()` → Handles HTTP GET requests 📨

---

### ⚙️ 2. Servlet Lifecycle in Action
1. Client sends a request ➡️
2. Tomcat receives it and calls `service()` ➡️
3. Depending on the method, it triggers `doGet()` or `doPost()`
4. Servlet sends a **response** back to the browser 🌐

---

## 🏗️ 3. Building an Embedded Tomcat Server

Instead of deploying to an external Tomcat, I used **Tomcat Embedded** 🧰 to run a server directly from Java code!

```java
Tomcat tomcat = new Tomcat();
tomcat.setPort(8080);
tomcat.getConnector();

Context context = tomcat.addContext("", null);
Tomcat.addServlet(context, "ServletDemo", new ServletDemo());
context.addServletMappingDecoded("/home", "ServletDemo");

tomcat.start();
tomcat.getServer().await();
