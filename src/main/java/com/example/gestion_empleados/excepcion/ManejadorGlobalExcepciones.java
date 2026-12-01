// Autor: Andres Neuta
package com.example.gestion_empleados.excepcion;

import java.util.HashMap;
import java.util.Map;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.FieldError;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

// Manejo global
@RestControllerAdvice
public class ManejadorGlobalExcepciones {

    // Excepción 404
    @ExceptionHandler(EmpleadoNoEncontradoException.class)
    public ResponseEntity<Map<String, String>> manejarEmpleadoNoEncontrado(
            EmpleadoNoEncontradoException excepcion) {
        return ResponseEntity.status(HttpStatus.NOT_FOUND)
                .body(Map.of("error", excepcion.getMessage()));
    }

    // Validación 400
    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity<Map<String, String>> manejarValidacion(
            MethodArgumentNotValidException excepcion) {
        Map<String, String> errores = new HashMap<>();
        for (FieldError errorCampo : excepcion.getBindingResult().getFieldErrors()) {
            errores.put(errorCampo.getField(), errorCampo.getDefaultMessage());
        }
        return ResponseEntity.badRequest().body(errores);
    }
}
