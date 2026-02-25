package com.example;

public class Persona {
 
// Atributos de la clase Persona
// caracteristicas que identifican a una persona    
private int cedula;
public String nombre;
public  String correo;
private int telefono;

// Constructor de la clase Persona
//contructor vacio
Persona() {
    System.out.println("Constructor vacio");
}

//constructor con parametros cedula 
Persona(int cedula) {
    System.out.println("Constructor con parametro cedula");
    this.cedula = cedula;
}

Persona(int cedula, String nombre, String correo, int telefono) {
    System.out.println("Constructor con parametros cedula, nombre, correo y telefono");
    this.cedula = cedula;
    this.nombre = nombre;
    this.correo = correo;
    this.telefono = telefono;

}

// Metodos de la clase Persona
public String hablar(String saludo){
    //System.out.println(saludo);
    return saludo + "bien gracias";
}

public void dormir(int horas){
    System.out.println("La persona duerme " + horas + " horas");
}

public int caminar(int pasos){
    //System.out.println("La persona camina " + pasos + " pasos");
    return pasos;

}

}




