package com.estebanleyton.gestionnomina.repository;

import com.estebanleyton.gestionnomina.model.Nomina;
import org.springframework.data.jpa.repository.JpaRepository;

/**
 * Repositorio para la entidad Nomina.
 * Proporciona métodos CRUD y consultas automáticas para las nóminas.
 */
public interface NominaRepository extends JpaRepository<Nomina, Long> {
    // JpaRepository incluye métodos para guardar, buscar, eliminar y listar nóminas.
}
