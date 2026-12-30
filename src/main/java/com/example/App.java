package com.example;

public class App {

    public static String greet(String name) {
        if (name == null || name.isBlank()) {
            return "Hello, World!";
        }
        return "Hello, " + name.trim() + "!";
    }

    public static int add(int a, int b) {
        return a + b;
    }

    public static void main(String[] args) {
        System.out.println(greet(args.length > 0 ? args[0] : null));
        System.out.println("2 + 3 = " + add(2, 3));
        System.out.println("Java version: " + System.getProperty("java.version"));
    }
}
