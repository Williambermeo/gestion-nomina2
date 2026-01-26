package com.estebanleyton.gestionnomina.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.*;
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
     */
    @NotBlank(message = "El nombre es obligatorio")
    @Size(min = 2, max = 80, message = "El nombre debe tener entre 2 y 80 caracteres")
    @Pattern(
            regexp = "^[a-zA-ZáéíóúÁÉÍÓÚñÑüÜ\\s'-]+$",
            message = "El nombre solo puede contener letras, espacios, apóstrofes y guiones"
    )
    @Column(nullable = false)
    private String nombre;

    /**
     * Número de cédula único para cada empleado (Cédula de Ciudadanía colombiana).
     */
    @NotBlank(message = "La cédula es obligatoria")
    @Size(min = 7, max = 10, message = "La cédula debe tener entre 7 y 10 dígitos")
    @Pattern(regexp = "^[0-9]+$", message = "La cédula solo puede contener números (sin puntos, comas ni espacios)")
    @Column(nullable = false, unique = true)
    private String cedula;

    /**
     * Salario base mensual del empleado.
     */
    @NotNull(message = "El salario base es obligatorio")
    @Positive(message = "El salario base debe ser un valor positivo")
    @Min(value = 1300000, message = "El salario base no puede ser inferior al salario mínimo legal vigente aproximado")
    @Column(nullable = false)
    private Double salarioBase;

    /**
     * Horas extras trabajadas por el empleado en el periodo.
     */
    @Min(value = 0, message = "Las horas extras no pueden ser negativas")
    private Integer horasExtras;

    /**
     * Total de ventas realizadas por el empleado en el periodo (si aplica comisión).
     */
    @Min(value = 0, message = "Las ventas realizadas no pueden ser negativas")
    private Double ventasRealizadas;

}