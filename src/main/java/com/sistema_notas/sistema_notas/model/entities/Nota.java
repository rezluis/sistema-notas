package com.sistema_notas.sistema_notas.model.entities;

import com.sistema_notas.sistema_notas.model.base.BaseEntity;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

@Entity
@Table(name = "tb_notas")
@Getter
@Setter
public class Nota extends BaseEntity {

    @Column(nullable = false)
    private double valor;

    @ManyToOne
    @JoinColumn(name = "id_disciplina")
    private Disciplina disciplina;

    @OneToOne(cascade = CascadeType.ALL)
    @JoinColumn(name = "id_estudante", referencedColumnName = "id")
    private Estudante estudante;

}
