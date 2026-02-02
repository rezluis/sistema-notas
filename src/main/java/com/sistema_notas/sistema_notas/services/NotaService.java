package com.sistema_notas.sistema_notas.services;

import com.sistema_notas.sistema_notas.mapper.NotaMapper;
import com.sistema_notas.sistema_notas.model.DTOs.request.NotaRequestDTO;
import com.sistema_notas.sistema_notas.model.DTOs.response.NotaResponseDTO;
import com.sistema_notas.sistema_notas.model.entities.Nota;
import com.sistema_notas.sistema_notas.repositories.NotaRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class NotaService {

    private final NotaRepository notaRepository;
    private final NotaMapper notaMapper;

    public NotaResponseDTO salvar(NotaRequestDTO notaRequestDTO){
        Nota nota = notaMapper.toEntity(notaRequestDTO);
        Nota notaSalva = notaRepository.save(nota);

        return notaMapper.toResponse(notaSalva);
    }

    public List<NotaResponseDTO> listarTodos(){
        return notaRepository.findAll().stream()
                .map(notaMapper::toResponse)
                .toList();
    }

    public NotaResponseDTO buscar(Long id){
        Nota nota = notaRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Nota não encontrada"));

        return notaMapper.toResponse(nota);
    }

    public NotaResponseDTO alterar(Long id, NotaRequestDTO notaRequestDTO){
        Nota nota = notaRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Nota não encontrada"));

        notaMapper.updateFromEntityFromDto(notaRequestDTO, nota);

        return notaMapper.toResponse(notaRepository.save(nota));
    }

    public void excluir(Long id){
        if(!notaRepository.existsById(id)){
            throw new RuntimeException("Nota não encontrada");
        }

        notaRepository.deleteById(id);
    }


}
