# Java 8 → 25 Features Demo

This project is a **hands-on demo of new Java features from Java 8 to Java 25**.  
It is designed to help developers **skill up quickly** and familiarize themselves with modern Java language enhancements, APIs, and JVM improvements.

## Features Covered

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

## Purpose

This project is intended as a **learning tool** for developers moving from **Java 8 to Java 25**, providing:

- Self-contained examples of each feature.
- Clear output demonstrating how the new APIs and language constructs work.
- A foundation for practicing modern Java patterns and best practices.

## How to Run

1. Make sure you have **Java 25 (or later preview versions enabled)** installed.
2. Compile and run the project:

```bash
javac -d out src/main/java/org/example/App.java
java -cp out org.example.App
