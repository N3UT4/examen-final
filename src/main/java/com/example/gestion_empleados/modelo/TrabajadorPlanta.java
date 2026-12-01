// Autor: Andres Neuta
package com.example.gestion_empleados.modelo;

// Herencia
public class TrabajadorPlanta extends Trabajador {
    private double bono;

    // Constructor de planta
    public TrabajadorPlanta(String nombre, double salarioBase, double bono) {
        super(nombre, salarioBase);
        this.bono = bono;
    }

    // Salario con bono
    @Override
    public double calcularSalario() {
        return salarioBase + bono;
    }
}
