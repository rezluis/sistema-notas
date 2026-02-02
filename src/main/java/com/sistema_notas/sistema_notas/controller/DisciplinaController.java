package com.sistema_notas.sistema_notas.controller;

import com.sistema_notas.sistema_notas.model.DTOs.request.DisciplinaRequestDTO;
import com.sistema_notas.sistema_notas.model.DTOs.response.DisciplinaResponseDTO;
import com.sistema_notas.sistema_notas.services.DisciplinaService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.util.UriComponentsBuilder;

import java.net.URI;
import java.util.List;

@RestController
@RequestMapping("/disciplina")
@RequiredArgsConstructor
public class DisciplinaController {

    private final DisciplinaService disciplinaService;

    @PostMapping
    public ResponseEntity<DisciplinaResponseDTO> salvar(@Valid @RequestBody DisciplinaRequestDTO disciplinaRequestDTO, UriComponentsBuilder uriBuilder){
        DisciplinaResponseDTO disciplinaResponseDTO = disciplinaService.salvar(disciplinaRequestDTO);
        URI uri = uriBuilder.path("/disciplina/{id}").buildAndExpand(disciplinaResponseDTO.id()).toUri();

        return ResponseEntity.created(uri).body(disciplinaResponseDTO);
    }

    @GetMapping
    public ResponseEntity<List<DisciplinaResponseDTO>> listarTodos(){
        return ResponseEntity.ok(disciplinaService.listarTodos());
    }

    @GetMapping("/{id}")
    public ResponseEntity<DisciplinaResponseDTO> buscar(@PathVariable Long id){
        return ResponseEntity.ok(disciplinaService.buscar(id));
    }

    @PutMapping("/{id}")
    public ResponseEntity<DisciplinaResponseDTO> atualizar(@PathVariable Long id, @Valid @RequestBody DisciplinaRequestDTO disciplinaRequestDTO){
        return ResponseEntity.ok(disciplinaService.atualizar(id,disciplinaRequestDTO));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> excluir(@PathVariable Long id){
        disciplinaService.excluir(id);
        return ResponseEntity.noContent().build();
    }
}
