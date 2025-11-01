package com.example.turmas.service.impl;

import com.example.turmas.api.dto.AlunoDto;
import com.example.turmas.domain.Aluno;
import com.example.turmas.domain.AlunoRepository;
import com.example.turmas.service.AlunoService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
public class AlunoServiceImpl implements AlunoService {

    private final AlunoRepository alunoRepository;

    @Override
    public Optional<AlunoDto> buscarPorId(Long idAluno) {
        return alunoRepository.findById(idAluno).map(this::toDto);
    }

    @Override
    public List<AlunoDto> buscarPorNome(String nome) {
        return alunoRepository.findByNomeContainingIgnoreCase(nome)
                .stream().map(this::toDto).toList();
    }

    private AlunoDto toDto(Aluno a) {
        return AlunoDto.builder()
                .id(a.getId())
                .nome(a.getNome())
                .turmaId(a.getTurma() != null ? a.getTurma().getId() : null)
                .build();
    }
}
