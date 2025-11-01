package com.example.turmas.api;

import com.example.turmas.api.dto.AlunoDto;
import com.example.turmas.service.AlunoService;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/alunos")
@RequiredArgsConstructor
@Tag(name = "Aluno", description = "API para gerenciamento de alunos")
public class AlunoController {

    private final AlunoService alunoService;

    @GetMapping("/{idAluno}")
    @Operation(summary = "Busca um aluno por ID", description = "Retorna os detalhes do aluno correspondente ao ID fornecido.")
    public ResponseEntity<AlunoDto> buscarPorId(@PathVariable Long idAluno) {
        return alunoService.buscarPorId(idAluno)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @GetMapping
    @Operation(summary = "Busca alunos por nome", description = "Retorna uma lista de alunos que correspondem ao nome fornecido.")
    public ResponseEntity<List<AlunoDto>> buscarPorNome(@RequestParam(name = "nome") String nome) {
        return ResponseEntity.ok(alunoService.buscarPorNome(nome));
    }
}
