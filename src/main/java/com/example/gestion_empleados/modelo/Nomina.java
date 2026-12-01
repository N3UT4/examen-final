// Autor: Andres Neuta
package com.example.gestion_empleados.modelo;

import java.util.List;

public class Nomina {

    // Suma polimórfica
    public static double calcularTotal(List<Trabajador> trabajadores) {
        double total = 0;
        for (Trabajador trabajador : trabajadores) {
            total += trabajador.calcularSalario();
        }
        return total;
    }
}
