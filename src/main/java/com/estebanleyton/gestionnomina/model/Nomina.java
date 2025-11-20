package com.estebanleyton.gestionnomina.model;

import jakarta.persistence.*;
import lombok.*;

/**
 * Representa la nómina calculada de un empleado para un periodo determinado.
 * Contiene detalles sobre salario, horas extras, comisiones y total a pagar.
 */
@Entity
@Table(name = "nominas")
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Nomina {

    /**
     * Identificador único de la nómina (clave primaria).
     */
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    /**
     * Relación con el empleado al que pertenece esta nómina.
     * No puede ser nulo.
     */
    @ManyToOne
    @JoinColumn(name = "empleado_id", nullable = false)
    private Empleado empleado;

    /**
     * Salario base del empleado para este cálculo.
     */
    private Double salarioBase;

    /**
     * Horas extras reportadas en el periodo.
     */
    private Integer horasExtras;

    /**
     * Ventas realizadas por el empleado en el periodo.
     */
    private Double ventas;

    /**
     * Comisión calculada (2% sobre ventas mayores a 10.000.000).
     */
    private Double comision;

    /**
     * Total neto a pagar al empleado (salario base + extras + comisión).
     */
    private Double totalNomina;

}
