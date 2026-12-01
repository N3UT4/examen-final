// Autor: Andres Neuta
package com.example.gestion_empleados.excepcion;

// Excepción 404
public class EmpleadoNoEncontradoException extends RuntimeException {

    public EmpleadoNoEncontradoException(String mensaje) {
        super(mensaje);
    }
}
