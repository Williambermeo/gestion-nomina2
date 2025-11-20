package com.estebanleyton.gestionnomina.service;

import com.estebanleyton.gestionnomina.model.Empleado;
import com.estebanleyton.gestionnomina.model.Nomina;

import java.util.List;

/**
 * Interfaz para el servicio de gestión de nóminas.
 * Define los métodos para cálculo y gestión de nóminas de empleados.
 */
public interface NominaService {

    /**
     * Calcula la nómina de un empleado basado en su salario, horas extras y ventas.
     *
     * @param empleado El empleado para el cual se calcula la nómina.
     * @return Objeto Nomina con los valores calculados.
     */
    Nomina calcularNomina(Empleado empleado);

    /**
     * Lista todas las nóminas calculadas.
     *
     * @return Lista de todas las nóminas.
     */
    List<Nomina> listarNominas();
}
