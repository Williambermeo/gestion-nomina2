package com.estebanleyton.gestionnomina.controller;

import com.estebanleyton.gestionnomina.model.Nomina;
import com.estebanleyton.gestionnomina.model.Empleado;
import com.estebanleyton.gestionnomina.service.NominaService;
import com.estebanleyton.gestionnomina.service.EmpleadoService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

/**
 * Controlador REST para operaciones relacionadas con la Nómina.
 */
@RestController
@RequestMapping("/api/nomina")
public class NominaController {

    @Autowired
    private NominaService nominaService;

    @Autowired
    private EmpleadoService empleadoService;

    /**
     * Calcular la nómina para un empleado dado.
     *
     * @param empleadoId ID del empleado
     * @return Nómina calculada o error 404 si no existe empleado
     */
    @PostMapping("/calcular/{empleadoId}")
    public ResponseEntity<Nomina> calcularNomina(@PathVariable Long empleadoId) {
        Optional<Empleado> empleadoOpt = empleadoService.buscarEmpleadoPorId(empleadoId);
        if (empleadoOpt.isEmpty()) {
            return ResponseEntity.notFound().build();
        }

        Nomina nominaCalculada = nominaService.calcularNomina(empleadoOpt.get());
        return ResponseEntity.ok(nominaCalculada);
    }

    /**
     * Listar todas las nóminas calculadas.
     *
     * @return Lista de nóminas
     */
    @GetMapping
    public List<Nomina> listarNominas() {
        return nominaService.listarNominas();
    }
}
