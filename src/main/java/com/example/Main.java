package com.example;

public class Main {
    public static void main(String[] args) {
        System.out.println("Hello world!");
        System.out.println("Suma: " + add(5, 3));
        System.out.println("Resta: " + subtract(10, 4));
        System.out.println("Es par: " + isEven(8));
    }

    public static int add(int a, int b) {
        return a + b;
    }

    public static int subtract(int a, int b) {
        return a - b;
    }

    public static boolean isEven(int number) {
        return number % 2 == 0;
    }
}