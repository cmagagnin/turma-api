package com.example.turmas.domain;

import jakarta.persistence.*;
import lombok.*;
import java.util.ArrayList;
import java.util.List;

@Entity
@Getter @Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Turma {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String nome;

    private String periodo;

    private String curso;

    @OneToMany(mappedBy = "turma", cascade = CascadeType.ALL, orphanRemoval = true)
    @Builder.Default
    private List<Aluno> alunos = new ArrayList<>();

    public void addAluno(Aluno a) {
        a.setTurma(this);
        this.alunos.add(a);
    }

    public void addAlunos(List<Aluno> lista) {
        for (Aluno a : lista) {
            addAluno(a);
        }
    }
}
