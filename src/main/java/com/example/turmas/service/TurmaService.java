package com.example.turmas.service;

import com.example.turmas.api.dto.AlunoDto;
import com.example.turmas.api.dto.TurmaDto;

import java.util.List;

public interface TurmaService {

    TurmaDto criar(TurmaDto dto);

    TurmaDto buscarPorId(Long id);

    List<TurmaDto> buscarTodas();

    TurmaDto buscarPorNome(String nome);

    List<TurmaDto> buscarPorPeriodo(String periodo);

    List<TurmaDto> buscarPorCurso(String curso);

    void deletar(Long id);

    void deletarPorDisciplinaId(Long disciplinaId);

    void criarPorDisciplinaId(Long disciplinaId);

    List<AlunoDto> adicionarAlunos(Long idTurma, List<AlunoDto> alunos);

    AlunoDto adicionarAluno(Long idTurma, AlunoDto aluno);

    List<AlunoDto> listarAlunos(Long idTurma);
}
