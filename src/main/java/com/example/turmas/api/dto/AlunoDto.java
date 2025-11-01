package com.example.turmas.api.dto;

import lombok.*;

@Getter @Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class AlunoDto {
    private Long id;
    private String nome;
    private Long turmaId;
}
