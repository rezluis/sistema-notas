package com.sistema_notas.sistema_notas.repositories;

import com.sistema_notas.sistema_notas.model.entities.Nota;
import org.springframework.data.jpa.repository.JpaRepository;

public interface NotaRepository extends JpaRepository<Nota,Long> {
}
