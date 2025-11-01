package com.example.turmas.api;

import com.example.turmas.api.dto.AlunoDto;
import com.example.turmas.api.dto.TurmaDto;
import com.example.turmas.service.TurmaService;
import com.example.turmas.shared.ResourceNotFoundException;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.util.UriComponentsBuilder;

import java.net.URI;
import java.util.List;

@RestController
@RequestMapping("/turmas")
@RequiredArgsConstructor
@Tag(name = "Turma", description = "API para gerenciamento de turmas")
public class TurmaController {

    private final TurmaService service;

    @PostMapping
    @Operation(summary = "Cria uma nova turma", description = "Cria uma nova turma com os dados fornecidos no corpo da requisição.")
    public ResponseEntity<TurmaDto> criar(@Valid @RequestBody TurmaDto dto, UriComponentsBuilder uriBuilder) {
        TurmaDto criada = service.criar(dto);
        URI uri = uriBuilder.path("/turmas/{id}").buildAndExpand(criada.getId()).toUri();
        return ResponseEntity.created(uri).body(criada);
    }

    @GetMapping("/{id}")
    @Operation(summary = "Busca uma turma por ID", description = "Retorna os detalhes da turma correspondente ao ID fornecido.")
    public ResponseEntity<TurmaDto> buscarPorId(@PathVariable Long id) {
        try {
            return ResponseEntity.ok(service.buscarPorId(id));
        } catch (ResourceNotFoundException e) {
            return ResponseEntity.notFound().build();
        }
    }

    @GetMapping
    @Operation(summary = "Busca turmas com filtros opcionais", description = "Retorna uma lista de turmas que correspondem aos filtros fornecidos (nome, período, curso). Se nenhum filtro for fornecido, retorna todas as turmas.")
    public ResponseEntity<List<TurmaDto>> buscarTodas(
            @RequestParam(required = false) String nome,
            @RequestParam(required = false) String periodo,
            @RequestParam(required = false) String curso) {
        if (nome != null) return ResponseEntity.ok(List.of(service.buscarPorNome(nome)));
        if (periodo != null) return ResponseEntity.ok(service.buscarPorPeriodo(periodo));
        if (curso != null) return ResponseEntity.ok(service.buscarPorCurso(curso));
        return ResponseEntity.ok(service.buscarTodas());
    }

    @DeleteMapping("/{id}")
    @Operation(summary = "Deleta uma turma por ID", description = "Deleta a turma correspondente ao ID fornecido.")
    public ResponseEntity<Void> deletar(@PathVariable Long id) {
        try {
            service.deletar(id);
            return ResponseEntity.noContent().build();
        } catch (ResourceNotFoundException e) {
            return ResponseEntity.notFound().build();
        }
    }

    @PostMapping("/{idTurma}/alunos")
    @Operation(summary = "Adiciona múltiplos alunos a uma turma", description = "Adiciona uma lista de alunos à turma correspondente ao ID fornecido.")
    public ResponseEntity<List<AlunoDto>> adicionarAlunos(@PathVariable Long idTurma, @RequestBody List<AlunoDto> alunos) {
        try {
            List<AlunoDto> salvos = service.adicionarAlunos(idTurma, alunos);
            return ResponseEntity.ok(salvos);
        } catch (ResourceNotFoundException e) {
            return ResponseEntity.notFound().build();
        }
    }

    @PostMapping("/{idTurma}/aluno")
    @Operation(summary = "Adiciona um aluno a uma turma", description = "Adiciona um aluno à turma correspondente ao ID fornecido.")
    public ResponseEntity<AlunoDto> adicionarAluno(@PathVariable Long idTurma, @RequestBody AlunoDto aluno) {
        try {
            AlunoDto salvo = service.adicionarAluno(idTurma, aluno);
            return ResponseEntity.ok(salvo);
        } catch (ResourceNotFoundException e) {
            return ResponseEntity.notFound().build();
        }
    }

    @GetMapping("/{idTurma}/alunos")
    @Operation(summary = "Lista alunos de uma turma", description = "Retorna a lista de alunos pertencentes à turma correspondente ao ID fornecido.")
    public ResponseEntity<List<AlunoDto>> listarAlunos(@PathVariable Long idTurma) {
        try {
            return ResponseEntity.ok(service.listarAlunos(idTurma));
        } catch (ResourceNotFoundException e) {
            return ResponseEntity.notFound().build();
        }
    }
}
