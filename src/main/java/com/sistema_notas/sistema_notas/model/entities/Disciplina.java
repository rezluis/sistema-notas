package com.sistema_notas.sistema_notas.model.entities;

import com.sistema_notas.sistema_notas.model.base.BaseEntity;
import jakarta.persistence.*;
import lombok.*;
import lombok.experimental.SuperBuilder;

import java.util.HashSet;
import java.util.Set;

@Entity
@Table(name = "tb_disciplina")
@Getter
@Setter
@SuperBuilder
@NoArgsConstructor
@AllArgsConstructor
public class Disciplina extends BaseEntity {

    @Column(nullable = false, unique = true)
    private String nomeDisciplina;

    @Column(nullable = false)
    private String nomeProfessor;

    @Column(nullable = false, unique = true)
    private String departamento;

    @ManyToMany(mappedBy = "disciplinas")
    private Set<Estudante> estudantes = new HashSet<>();

    @OneToMany(mappedBy = "disciplina")
    private Set<Nota> notas = new HashSet<>();
}
