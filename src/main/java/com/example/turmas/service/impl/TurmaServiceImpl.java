package com.example.turmas.service.impl;

import com.example.turmas.api.dto.AlunoDto;
import com.example.turmas.api.dto.TurmaDto;
import com.example.turmas.domain.Aluno;
import com.example.turmas.domain.AlunoRepository;
import com.example.turmas.domain.Turma;
import com.example.turmas.domain.TurmaRepository;
import com.example.turmas.service.TurmaService;
import com.example.turmas.shared.ResourceNotFoundException;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
@Transactional
public class TurmaServiceImpl implements TurmaService {

    private final TurmaRepository repository;
    private final AlunoRepository alunoRepository;

    @Override
    public TurmaDto criar(TurmaDto dto) {
        Turma turma = new Turma();
        turma.setNome(dto.getNome());
        turma.setPeriodo(dto.getPeriodo());
        turma.setCurso(dto.getCurso());

        if (dto.getAlunos() != null && !dto.getAlunos().isEmpty()) {
            List<Aluno> filhos = dto.getAlunos().stream()
                    .map(a -> Aluno.builder().nome(a.getNome()).build())
                    .toList();
            turma.addAlunos(filhos);
        }

        Turma salva = repository.save(turma);
        return toDto(salva, true);
    }

    @Override
    public TurmaDto buscarPorId(Long id) {
        Turma turma = repository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Turma não encontrada: " + id));
        return toDto(turma, true);
    }

    @Override
    public List<TurmaDto> buscarTodas() {
        return repository.findAll().stream().map(t -> toDto(t, false)).toList();
    }

    @Override
    public TurmaDto buscarPorNome(String nome) {
        Turma turma = repository.findByNomeIgnoreCase(nome)
                .orElseThrow(() -> new ResourceNotFoundException("Turma não encontrada: " + nome));
        return toDto(turma, true);
    }

    @Override
    public List<TurmaDto> buscarPorPeriodo(String periodo) {
        return repository.findByPeriodoIgnoreCase(periodo).stream().map(t -> toDto(t, false)).toList();
    }

    @Override
    public List<TurmaDto> buscarPorCurso(String curso) {
        return repository.findByCursoIgnoreCase(curso).stream().map(t -> toDto(t, false)).toList();
    }

    @Override
    public void deletar(Long id) {
        if (!repository.existsById(id)) {
            throw new ResourceNotFoundException("Turma não encontrada: " + id);
        }
        repository.deleteById(id);
    }

    @Override
    public void deletarPorDisciplinaId(Long disciplinaId) {
        repository.deleteById(disciplinaId);
    }

    @Override
    public void criarPorDisciplinaId(Long disciplinaId) {
        repository.save(new Turma());
    }

    @Override
    public List<AlunoDto> adicionarAlunos(Long idTurma, List<AlunoDto> alunos) {
        Turma turma = repository.findById(idTurma)
                .orElseThrow(() -> new ResourceNotFoundException("Turma não encontrada: " + idTurma));
        List<Aluno> entidades = alunos.stream()
                .map(dto -> Aluno.builder().nome(dto.getNome()).turma(turma).build())
                .toList();
        List<Aluno> salvos = alunoRepository.saveAll(entidades);
        return salvos.stream().map(this::toAlunoDto).toList();
    }

    @Override
    public AlunoDto adicionarAluno(Long idTurma, AlunoDto aluno) {
        Turma turma = repository.findById(idTurma)
                .orElseThrow(() -> new ResourceNotFoundException("Turma não encontrada: " + idTurma));
        Aluno entidade = Aluno.builder().nome(aluno.getNome()).turma(turma).build();
        Aluno salvo = alunoRepository.save(entidade);
        return toAlunoDto(salvo);
    }

    @Override
    public List<AlunoDto> listarAlunos(Long idTurma) {
        if (!repository.existsById(idTurma)) {
            throw new ResourceNotFoundException("Turma não encontrada: " + idTurma);
        }
        return alunoRepository.findByTurmaId(idTurma).stream().map(this::toAlunoDto).toList();
    }

    private TurmaDto toDto(Turma t, boolean incluirAlunos) {
        TurmaDto.TurmaDtoBuilder b = TurmaDto.builder()
                .id(t.getId())
                .nome(t.getNome())
                .periodo(t.getPeriodo())
                .curso(t.getCurso());
        if (incluirAlunos && t.getAlunos() != null) {
            b.alunos(t.getAlunos().stream().map(this::toAlunoDto).toList());
        }
        return b.build();
    }

    private AlunoDto toAlunoDto(Aluno a) {
        return AlunoDto.builder()
                .id(a.getId())
                .nome(a.getNome())
                .turmaId(a.getTurma() != null ? a.getTurma().getId() : null)
                .build();
    }
}
