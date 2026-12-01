// Autor: Andres Neuta
package com.example.gestion_empleados.modelo;

// Abstracción
public abstract class Trabajador {
    protected String nombre;
    protected double salarioBase;

    // Constructor base
    public Trabajador(String nombre, double salarioBase) {
        this.nombre = nombre;
        this.salarioBase = salarioBase;
    }

    // Polimorfismo
    public abstract double calcularSalario();
}
