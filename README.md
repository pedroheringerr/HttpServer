# 🌐 Raw Java HTTP Server

## 📖 Introduction to Computing - Final Project

This repository contains a simple, multi-threaded HTTP Web Server built from scratch using **Java Sockets**. 

This project was developed as the final assignment for the *Introduction to Computing* course. The primary goal is to demonstrate a deep understanding of network communication, the TCP/IP stack, and the HTTP protocol by implementing the application layer manually, without relying on high-level web frameworks.

## 🚀 Project Context & Learning Evolution

In my previous coursework, I developed a full-stack **Expense Tracker using Django**. While Django is a powerful framework that abstracts complex operations, it often hides the underlying mechanisms of how the web truly works.

For this final project, I decided to take a **"low-level" approach**:
- Instead of `pip install django`, I used standard **Java I/O**.
- Instead of returning a `render()` function, I manually constructed **HTTP Headers** and **Status Codes**.
- Instead of an automatic WSGI server, I managed the `ServerSocket` and client connections directly.

This shift represents a significant step in my learning curve, moving from **using tools** to **understanding how tools are built**.

## 🛠️ Tech Stack

- **Language:** Java
- **Networking:** `java.net.ServerSocket`, `java.net.Socket`
- **Protocol:** HTTP/1.1 (Implementation of GET requests)
- **Concurrency:** Basic connection handling loop

## ⚙️ How It Works

The server listens on port `8080`. When a browser makes a request:
1. The server accepts the TCP connection via `server.accept()`.
2. It reads the incoming request stream (logging the headers to the console).
3. It constructs a valid raw HTTP response, including:
    - **Status Line:** `HTTP/1.1 200 OK`
    - **Headers:** `Content-Type`, `Content-Length`
    - **Body:** HTML content
4. The response is flushed to the output stream, rendering the page in the client's browser.

## 📦 How to Run

### Prerequisites
- Java Development Kit (JDK) installed (version 8 or higher).

### Steps

1. **Clone the repository:**
   ```bash
   git clone [https://github.com/your-username/your-repo-name.git](https://github.com/your-username/your-repo-name.git)
   cd your-repo-name
