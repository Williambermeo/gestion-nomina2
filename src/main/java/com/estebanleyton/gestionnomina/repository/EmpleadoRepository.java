package com.estebanleyton.gestionnomina.repository;

import com.estebanleyton.gestionnomina.model.Empleado;
import org.springframework.data.jpa.repository.JpaRepository;

/**
 * Repositorio para la entidad Empleado.
 * Proporciona métodos CRUD y consultas automáticas para los empleados.
 */
public interface EmpleadoRepository extends JpaRepository<Empleado, Long> {
    // JpaRepository ya proporciona métodos como save, findById, findAll, deleteById, etc.
}
