package com.estebanleyton.gestionnomina.model;

import jakarta.persistence.*;
import lombok.*;

/**
 * Representa un empleado de la empresa.
 * Contiene datos personales y salariales para el cálculo de nómina.
 */
@Entity
@Table(name = "empleados")
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Empleado {

    /**
     * Identificador único del empleado (clave primaria).
     */
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    /**
     * Nombre completo del empleado.
     * No puede ser nulo.
     */
    @Column(nullable = false)
    private String nombre;

    /**
     * Número de cédula único para cada empleado.
     * No puede ser nulo y debe ser único.
     */
    @Column(nullable = false, unique = true)
    private String cedula;

    /**
     * Salario base mensual del empleado.
     * No puede ser nulo.
     */
    @Column(nullable = false)
    private Double salarioBase;

    /**
     * Horas extras trabajadas por el empleado en el periodo.
     * Puede ser nulo o cero si no aplica.
     */
    private Integer horasExtras;

    /**
     * Total de ventas realizadas por el empleado en el periodo.
     * Puede ser nulo o cero si no aplica.
     */
    private Double ventasRealizadas;

}
