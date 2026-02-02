package com.sistema_notas.sistema_notas.controller;

import com.sistema_notas.sistema_notas.model.DTOs.request.EstudanteRequestDTO;
import com.sistema_notas.sistema_notas.model.DTOs.response.EstudanteResponseDTO;
import com.sistema_notas.sistema_notas.services.EstudanteService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.util.UriComponentsBuilder;

import java.net.URI;
import java.util.List;

@RestController
@RequestMapping("/estudante")
@RequiredArgsConstructor
public class EstudanteController {

    private final EstudanteService estudanteService;

    @PostMapping
    public ResponseEntity<EstudanteResponseDTO> salvar(@Valid @RequestBody EstudanteRequestDTO estudanteRequestDTO, UriComponentsBuilder uriBuilder){
        EstudanteResponseDTO estudanteResponseDTO = estudanteService.salvar(estudanteRequestDTO);
        URI uri = uriBuilder.path("/estudante/{id}").buildAndExpand(estudanteResponseDTO.id()).toUri();

        return ResponseEntity.created(uri).body(estudanteResponseDTO);
    }

    @GetMapping
    public ResponseEntity<List<EstudanteResponseDTO>> listar(){
        return ResponseEntity.ok(estudanteService.listarTodos());
    }

    @GetMapping("/{id}")
    public ResponseEntity<EstudanteResponseDTO> buscar(@PathVariable Long id){
        return ResponseEntity.ok(estudanteService.buscar(id));
    }

    @PutMapping("/{id}")
    public ResponseEntity<EstudanteResponseDTO> alterar(@PathVariable Long id, @Valid @RequestBody EstudanteRequestDTO estudanteRequestDTO){
        return ResponseEntity.ok(estudanteService.atualizar(id,estudanteRequestDTO));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> excluir(@PathVariable Long id){
        estudanteService.excluir(id);
        return ResponseEntity.noContent().build();
    }

    @PostMapping("/{idDisciplina}/matriculas/{idEstudante}")
    public ResponseEntity<EstudanteResponseDTO> matricular(@PathVariable Long idDisciplina, @PathVariable Long idEstudante){
        return ResponseEntity.ok(estudanteService.matricular(idDisciplina,idEstudante));
    }
}
