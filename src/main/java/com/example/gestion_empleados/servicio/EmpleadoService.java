// Autor: Andres Neuta
package com.example.gestion_empleados.servicio;

import java.util.List;
import org.springframework.stereotype.Service;
import com.example.gestion_empleados.excepcion.EmpleadoNoEncontradoException;
import com.example.gestion_empleados.modelo.Empleado;
import com.example.gestion_empleados.repositorio.EmpleadoRepository;

// Lógica de empleados
@Service
public class EmpleadoService {
    private final EmpleadoRepository empleadoRepository;

    // Inyección por constructor
    public EmpleadoService(EmpleadoRepository empleadoRepository) {
        this.empleadoRepository = empleadoRepository;
    }

    public List<Empleado> listar() {
        return empleadoRepository.findAll();
    }

    public Empleado buscarPorId(Long id) {
        return empleadoRepository.findById(id)
                .orElseThrow(() -> new EmpleadoNoEncontradoException(
                        "Empleado no encontrado con id: " + id));
    }

    public Empleado crear(Empleado empleado) {
        empleado.setId(null);
        return empleadoRepository.save(empleado);
    }

    public Empleado actualizar(Long id, Empleado datos) {
        Empleado existente = buscarPorId(id);
        existente.setNombre(datos.getNombre());
        existente.setCargo(datos.getCargo());
        existente.setSalario(datos.getSalario());
        existente.setEmail(datos.getEmail());
        return empleadoRepository.save(existente);
    }

    public void eliminar(Long id) {
        empleadoRepository.delete(buscarPorId(id));
    }
}
