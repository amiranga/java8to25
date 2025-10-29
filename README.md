# 🚀 Java 8 → 25 Features Demo

This project is a **hands-on demo of new Java features from Java 8 to Java 25**.  
It is designed to help developers **skill up quickly** and familiarize themselves with modern Java language enhancements, APIs, and JVM improvements.

---

## ✨ Features Covered

- **Local-Variable Type Inference (`var`)**
- **Text Blocks** (multi-line strings)
- **Switch Expressions**
- **Records** (immutable data classes)
- **Pattern Matching** (`instanceof` and switch)
- **Sealed Classes**
- **Collection Factory Methods** (`List.of`, `Set.of`, `Map.of`)
- **Optional Enhancements** (`ifPresentOrElse`, `or`)
- **Stream API Enhancements** (`takeWhile`, `dropWhile`)
- **String API Updates** (`isBlank`, `strip`, `repeat`, `lines`)
- **Virtual Threads** (Project Loom)
- **Random API Enhancements**
- **Helpful NullPointerExceptions**

---



## 🎯 Summary

### 🧠 Modern Patterns & Practices

- **Functional programming** – streams, lambdas, method references, record classes
- **Immutability** – records + immutable collections
- **Concurrency with virtual threads** – lightweight replacement for `ExecutorService`
- **Pattern matching** – reduces boilerplate and improves readability
- **Text Blocks** – simplifies SQL/JSON templates
- **Sealed types** – safer API design, better compiler checking

---

### ⚙️ Project Loom & Structured Concurrency

- **Virtual Threads** allow millions of concurrent threads without exhausting OS threads
- **Structured Concurrency** groups related tasks logically, simplifying error handling and lifecycle
- Replaces complex `CompletableFuture` chains in many use cases

---

### 🧩 Preview / Incubator Features (Java 17 → 25)

- **Record patterns** in switch statements
- **Pattern matching for deconstruction**
- **Foreign Function & Memory API (FFM)** – modern replacement for JNI
- **Scoped values / structured concurrency** – lightweight alternatives to thread-locals

> ⚠️ These features are essential for modern, high-performance Java applications

---

### 🛠️ Tooling & JVM Improvements

- **JLink** – build lightweight custom JREs
- **JPackage** – create native installers
- **Flight Recorder / Mission Control** – improved profiling and debugging
- **Garbage Collector options:** ZGC, Shenandoah for low-latency applications

---

### 🧭 Suggested Learning Path

1. **Language basics:** `var`, text blocks, records, switch expressions
2. **Collections & Streams:** new factory methods, Optional updates
3. **Pattern Matching & Sealed Classes**
4. **Virtual Threads / Project Loom** – high-priority for server apps
5. **Immutable + Functional Programming**
6. **JVM & GC enhancements**
7. **Preview Features** – for cutting-edge projects

---

### 🏃 How to Run

1. Install **Java 25 (with preview features enabled)**
2. Compile and run the demo:

```bash
javac --enable-preview -d out src/main/java/org/example/App.java
java --enable-preview -cp out org.example.App
