package com.example.turmas.service;

import com.example.turmas.api.dto.AlunoDto;

import java.util.List;
import java.util.Optional;

public interface AlunoService {
    Optional<AlunoDto> buscarPorId(Long idAluno);
    List<AlunoDto> buscarPorNome(String nome);
}
