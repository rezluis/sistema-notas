package com.sistema_notas.sistema_notas.repositories;

import com.sistema_notas.sistema_notas.model.entities.Disciplina;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface DisciplinaRepository extends JpaRepository<Disciplina, Long> {
}
