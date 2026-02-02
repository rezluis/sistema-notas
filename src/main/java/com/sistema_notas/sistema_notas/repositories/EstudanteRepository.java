package com.sistema_notas.sistema_notas.repositories;

import com.sistema_notas.sistema_notas.model.entities.Estudante;
import org.springframework.data.jpa.repository.JpaRepository;

public interface EstudanteRepository extends JpaRepository<Estudante,Long> {
}
