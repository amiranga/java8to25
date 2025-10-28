package org.amiranga;

import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.Set;
import java.util.concurrent.Executors;
import java.util.random.RandomGenerator;

// Sealed Classes example
sealed interface Shape permits Circle, Square {
}

/**
 * Java 25 Features Demo
 */
public class App {
    public static void main(String[] args) {

        // -------------------------------
        // Local-Variable Type Inference
        // -------------------------------
        var name = "Java 25";
        var list = List.of(1, 2, 3);
        System.out.println("Local-Variable Type Inference: name=" + name + ", list=" + list);

        // -------------------------------
        // Text Blocks (Multi-line Strings)
        // -------------------------------
        String json = """
                {
                    "name": "Alice",
                    "age": 30
                }
                """;
        System.out.println("Text Blocks Example: " + json);

        // -------------------------------
        // Switch Expressions
        // -------------------------------
        int day = 3;
        String type = switch (day) {
            case 1, 2, 3 -> "Weekday";
            case 6, 7 -> "Weekend";
            default -> "Unknown";
        };
        System.out.println("Switch Expressions: day=" + day + ", type=" + type);

        // -------------------------------
        // Records (Immutable Data Classes)
        // -------------------------------
        record Person(String name, int age) {
        }
        Person p = new Person("Bob", 25);
        System.out.println("Record Example: name=" + p.name() + ", age=" + p.age());

        // -------------------------------
        // Pattern Matching for instanceof
        // -------------------------------
        Object obj = "hello";
        if (obj instanceof String s) {
            System.out.println("Pattern Matching instanceof: " + s.toUpperCase());
        }

        // -------------------------------
        // Pattern Matching for Switch (Preview)
        // -------------------------------
        Object obj2 = 42;
        String result = switch (obj2) {
            case Integer i -> "Integer: " + i;
            case String s -> "String: " + s;
            default -> "Unknown";
        };
        System.out.println("Pattern Matching Switch: obj2=" + obj2 + ", result=" + result);

        // -------------------------------
        // Collection Factory Methods
        // -------------------------------
        List<String> list2 = List.of("A", "B");
        Set<Integer> set2 = Set.of(1, 2, 3);
        Map<String, Integer> map2 = Map.of("x", 1, "y", 2);
        System.out.println("Collection Factory Methods: list=" + list2 + ", set=" + set2 + ", map=" + map2);

        // -------------------------------
        // Optional Enhancements
        // -------------------------------
        Optional<String> opt = Optional.of("Hello");
        opt.ifPresentOrElse(System.out::println, () -> System.out.println("Empty"));

        Optional<String> fallback = opt.or(() -> Optional.of("Fallback"));
        System.out.println("Optional or(): " + fallback.get());

        // -------------------------------
        // Stream API Enhancements
        // -------------------------------
        List<Integer> numbers = List.of(1, 2, 3, 4, 5);
        System.out.print("Stream takeWhile (<4): ");
        numbers.stream().takeWhile(n -> n < 4).forEach(n -> System.out.print(n + " "));
        System.out.println();

        // -------------------------------
        // String Updates
        // -------------------------------
        String s = "   Java 25   ";
        System.out.println("String isBlank(): " + s.isBlank());
        System.out.println("String strip(): '" + s.strip() + "'");
        System.out.println("String repeat(): " + "abc".repeat(3));
        System.out.println("String lines() count: " + "a\nb\nc".lines().count());

        // -------------------------------
        // Virtual Threads (Project Loom)
        // -------------------------------
        Thread.startVirtualThread(() -> System.out.println("Hello Virtual Thread!"));

        var executor = Executors.newVirtualThreadPerTaskExecutor();
        executor.submit(() -> System.out.println("Concurrent Task with Virtual Thread"));
        executor.close();

        // -------------------------------
        // Random API (Java 17+)
        // -------------------------------
        RandomGenerator rng = RandomGenerator.getDefault();
        int value = rng.nextInt(0, 100);
        System.out.println("RandomGenerator Example: " + value);

        // -------------------------------
        // Helpful NullPointerExceptions
        // -------------------------------
        try {
            String nullStr = null;
            nullStr.length();
        } catch (Exception e) {
            System.out.println("Helpful NullPointerException: " + e);
        }
    }
}

// -------------------------------
// Sealed Classes Implementation
// -------------------------------
final class Circle implements Shape {
}

final class Square implements Shape {
}
