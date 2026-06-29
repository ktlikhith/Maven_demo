package com.example.app;

public class App {

    public static void main(String[] args) {
        System.out.println("=================================");
        System.out.println(" Hello from Maven Demo App!");
        System.out.println(" Built and run via Jenkins Pipeline");
        System.out.println("=================================");
        System.out.println("Result of add(5, 7) = " + add(5, 7));
    }

    public static int add(int a, int b) {
        return a + b;
    }
}
