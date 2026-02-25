package com.example;

public class Main {
    public static void main(String[] args) {

        Persona persona1 = new Persona(123456789, "Juan Perez", "perez@gmail.com", 1234567890);
        System.out.println("Persona creada: " + persona1.nombre + ", " + persona1.correo);
        System.out.println(persona1);


        //llamar al metodo hablar
        String saludo = persona1.hablar("Hola, ¿cómo estás? ");
        System.out.println(saludo);

        persona1.dormir(8);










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