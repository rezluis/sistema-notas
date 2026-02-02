package com.sistema_notas.sistema_notas.controller;

import com.sistema_notas.sistema_notas.model.DTOs.request.NotaRequestDTO;
import com.sistema_notas.sistema_notas.model.DTOs.response.NotaResponseDTO;
import com.sistema_notas.sistema_notas.services.NotaService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.util.UriComponentsBuilder;

import java.net.URI;
import java.util.List;

@RestController
@RequestMapping("/notas")
@RequiredArgsConstructor
public class NotaController {

    private final NotaService notaService;

    @PostMapping
    public ResponseEntity<NotaResponseDTO> salvar(@Valid @RequestBody NotaRequestDTO notaRequestDTO, UriComponentsBuilder uriBuilder){
        NotaResponseDTO notaResponseDTO = notaService.salvar(notaRequestDTO);
        URI uri = uriBuilder.path("/notas/{id}").buildAndExpand(notaResponseDTO.id()).toUri();

        return ResponseEntity.created(uri).body(notaResponseDTO);
    }

    @GetMapping
    public ResponseEntity<List<NotaResponseDTO>> listarTodos(){
        return ResponseEntity.ok(notaService.listarTodos());
    }

    @GetMapping("/{id}")
    public ResponseEntity<NotaResponseDTO> buscar(@PathVariable Long id){
        return ResponseEntity.ok(notaService.buscar(id));
    }

    @PutMapping("/{id}")
    public ResponseEntity<NotaResponseDTO> alterar(@PathVariable Long id, @Valid @RequestBody NotaRequestDTO notaRequestDTO){
        return ResponseEntity.ok(notaService.alterar(id,notaRequestDTO));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> excluir(@PathVariable Long id){
        notaService.excluir(id);
        return ResponseEntity.noContent().build();
    }
}
