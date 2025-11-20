package com.estebanleyton.gestionnomina.service;

import com.estebanleyton.gestionnomina.model.Empleado;

import java.util.List;
import java.util.Optional;

/**
 * Interfaz para el servicio de gestión de empleados.
 * Define los métodos para operaciones CRUD sobre empleados.
 */
public interface EmpleadoService {

    /**
     * Obtiene la lista de todos los empleados registrados.
     *
     * @return lista de empleados
     */
    List<Empleado> listarEmpleados();

    /**
     * Busca un empleado por su ID.
     *
     * @param id Identificador del empleado
     * @return Optional que contiene el empleado si se encuentra, vacío si no.
     */
    Optional<Empleado> buscarEmpleadoPorId(Long id);

    /**
     * Guarda o actualiza un empleado.
     *
     * @param empleado Objeto empleado a guardar
     * @return empleado guardado
     */
    Empleado guardarEmpleado(Empleado empleado);

    /**
     * Elimina un empleado por su ID.
     *
     * @param id Identificador del empleado a eliminar
     */
    void eliminarEmpleado(Long id);
}
