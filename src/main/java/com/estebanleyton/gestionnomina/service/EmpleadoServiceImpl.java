package com.estebanleyton.gestionnomina.service;

import com.estebanleyton.gestionnomina.model.Empleado;
import com.estebanleyton.gestionnomina.repository.EmpleadoRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

/**
 * Implementación del servicio para la gestión de empleados.
 * Utiliza el repositorio para realizar operaciones CRUD sobre empleados.
 */
@Service
public class EmpleadoServiceImpl implements EmpleadoService {

    private final EmpleadoRepository empleadoRepository;

    /**
     * Constructor para inyección de dependencias.
     *
     * @param empleadoRepository Repositorio de empleados
     */
    @Autowired
    public EmpleadoServiceImpl(EmpleadoRepository empleadoRepository) {
        this.empleadoRepository = empleadoRepository;
    }

    /**
     * Obtiene la lista completa de empleados.
     *
     * @return lista de empleados
     */
    @Override
    public List<Empleado> listarEmpleados() {
        return empleadoRepository.findAll();
    }

    /**
     * Busca un empleado por su ID.
     *
     * @param id Identificador del empleado
     * @return Optional con el empleado si existe, vacío si no.
     */
    @Override
    public Optional<Empleado> buscarEmpleadoPorId(Long id) {
        return empleadoRepository.findById(id);
    }

    /**
     * Guarda o actualiza un empleado en la base de datos.
     *
     * @param empleado Objeto empleado a guardar
     * @return empleado guardado
     */
    @Override
    public Empleado guardarEmpleado(Empleado empleado) {
        return empleadoRepository.save(empleado);
    }

    /**
     * Elimina un empleado por su ID.
     *
     * @param id Identificador del empleado a eliminar
     */
    @Override
    public void eliminarEmpleado(Long id) {
        empleadoRepository.deleteById(id);
    }
}
