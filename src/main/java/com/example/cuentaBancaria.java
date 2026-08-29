package com.example;

public class cuentaBancaria {

    // Atributos
    private String titular;
    private double saldo;

    //Constructor
    public cuentaBancaria(String titular, double saldoInicial) {
        this.titular = titular;
        if (saldoInicial < 0) {
            this.saldo = 0;
        } else {
            this.saldo = saldoInicial;
        }
    }

    //Getters y Setters
    public String getTitular() {
        return titular;
    }

    public void setTitular(String titular) {
        this.titular = titular;
    }

    // Solo getter para el saldo
    public double getSaldo() {
        return saldo;
    }

    //Metodo depositar
    public void depositar(double cantidad) {
        if (cantidad > 0) {
            this.saldo += cantidad;
        }
    }

    //Metodo retirar
    public void retirar(double cantidad) {
        if (cantidad > 0 && cantidad <= this.saldo) {
            this.saldo -= cantidad;
        }else{
            System.out.println("No se puede retirar esa cantidad. Saldo insuficiente.");
        }

    }

}