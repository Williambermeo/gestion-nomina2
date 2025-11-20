package com.estebanleyton.gestionnomina.service;

import com.estebanleyton.gestionnomina.model.Empleado;
import com.estebanleyton.gestionnomina.model.Nomina;
import com.estebanleyton.gestionnomina.repository.NominaRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

/**
 * Implementación del servicio para la gestión y cálculo de nóminas.
 */
@Service
public class NominaServiceImpl implements NominaService {

    private final NominaRepository nominaRepository;

    @Autowired
    public NominaServiceImpl(NominaRepository nominaRepository) {
        this.nominaRepository = nominaRepository;
    }

    /**
     * Calcula la nómina para un empleado considerando:
     * - Salario base
     * - Horas extras (valor hora extra = salario base / 240 * 1.5)
     * - Comisión 2% por ventas mayores a 10.000.000
     * Guarda la nómina calculada en la base de datos y retorna el objeto.
     *
     * @param empleado Empleado para calcular la nómina
     * @return Nomina calculada y guardada
     */
    @Override
    public Nomina calcularNomina(Empleado empleado) {
        if (empleado == null) {
            throw new IllegalArgumentException("Empleado no puede ser nulo");
        }

        double salarioBase = empleado.getSalarioBase() != null ? empleado.getSalarioBase() : 0;
        int horasExtras = empleado.getHorasExtras() != null ? empleado.getHorasExtras() : 0;
        double ventas = empleado.getVentasRealizadas() != null ? empleado.getVentasRealizadas() : 0;

        // Calcular valor hora extra (salario base / 240 horas mensuales * 1.5)
        double valorHoraExtra = (salarioBase / 240) * 1.5;
        double totalHorasExtras = valorHoraExtra * horasExtras;

        // Calcular comisión 2% si ventas > 10.000.000
        double comision = ventas > 10_000_000 ? ventas * 0.02 : 0;

        // Total nómina
        double totalNomina = salarioBase + totalHorasExtras + comision;

        Nomina nomina = Nomina.builder()
                .empleado(empleado)
                .salarioBase(salarioBase)
                .horasExtras(horasExtras)
                .ventas(ventas)
                .comision(comision)
                .totalNomina(totalNomina)
                .build();

        // Guardar la nómina en base de datos
        return nominaRepository.save(nomina);
    }

    /**
     * Lista todas las nóminas registradas.
     *
     * @return lista de nóminas
     */
    @Override
    public List<Nomina> listarNominas() {
        return nominaRepository.findAll();
    }
}
