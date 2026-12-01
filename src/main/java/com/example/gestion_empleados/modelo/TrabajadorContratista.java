// Autor: Andres Neuta
package com.example.gestion_empleados.modelo;

// Herencia
public class TrabajadorContratista extends Trabajador {
    private int horas;
    private double valorHora;

    // Salario base en cero
    public TrabajadorContratista(String nombre, int horas, double valorHora) {
        super(nombre, 0);
        this.horas = horas;
        this.valorHora = valorHora;
    }

    // Pago por horas
    @Override
    public double calcularSalario() {
        return horas * valorHora;
    }
}
