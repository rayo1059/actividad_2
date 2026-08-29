package com.example;

public class Main {
    public static void main(String[] args) {
        
        Libro l1 = new Libro();
        l1.mostrarDetalles(); 

        Libro l2 = new Libro("Harry Potter", "J.K. Rowling");
        l2.mostrarDetalles();

        Libro l3 = new Libro("El Señor de los Anillos", "J.R.R. Tolkien", 1200);
        l3.mostrarDetalles();

        System.out.println();


    
        //Ejercicio 2 (CuentaBancaria)
        cuentaBancaria cuenta = new cuentaBancaria("Maria", 500);
        cuenta.depositar(200);
        System.out.println(cuenta.getSaldo()); // Debería ser 700.0

        cuenta.retirar(1000); // fondos insuficientes

        System.out.println();


        //Ejercicio 3 (Estudiante)
        System.out.println("Ejercicio 3 (Estudiante)");
        estudiante e = new estudiante("Pedro", 21, 2.5);
        e.mostrarInfo(); // Debería indicar REPROBADO
    }
}
    