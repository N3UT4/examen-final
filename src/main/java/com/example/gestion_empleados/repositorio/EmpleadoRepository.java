// Autor: Andres Neuta
package com.example.gestion_empleados.repositorio;

import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import com.example.gestion_empleados.modelo.Empleado;

public interface EmpleadoRepository extends JpaRepository<Empleado, Long> {
    List<Empleado> findByCargo(String cargo);

    List<Empleado> findBySalarioGreaterThan(double salario);

    boolean existsByEmail(String email);

    // Consulta JPQL
    @Query("SELECT AVG(e.salario) FROM Empleado e")
    Double salarioPromedio();
}
