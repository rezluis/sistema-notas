package com.sistema_notas.sistema_notas.model.entities;

import com.sistema_notas.sistema_notas.model.base.BaseEntity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.experimental.SuperBuilder;

import java.util.HashSet;
import java.util.Set;

@Entity
@Table(name = "tb_estudante")
@Getter
@Setter
@SuperBuilder
@AllArgsConstructor
@NoArgsConstructor
public class Estudante extends BaseEntity {

    @Column(nullable = false)
    private String nome;

    @Column(nullable = false, unique = true)
    private String email;

    @Column(nullable = false)
    private Integer idade;

    @ManyToMany
    @JoinTable(name = "tb_matriculas",
            joinColumns=
                @JoinColumn(name = "id_estudante", referencedColumnName = "id"),
            inverseJoinColumns=
                @JoinColumn(name = "id_disciplina", referencedColumnName = "id"))
    private Set<Disciplina> disciplinas = new HashSet<>();

    public void adicionarDisciplina(Disciplina disciplina){
        this.disciplinas.add(disciplina);
    }

    public void removerDisciplina(Disciplina disciplina){
        this.disciplinas.remove(disciplina);
    }
}
