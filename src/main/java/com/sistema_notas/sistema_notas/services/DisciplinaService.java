package com.sistema_notas.sistema_notas.services;

import com.sistema_notas.sistema_notas.mapper.DisciplinaMapper;
import com.sistema_notas.sistema_notas.model.DTOs.request.DisciplinaRequestDTO;
import com.sistema_notas.sistema_notas.model.DTOs.response.DisciplinaResponseDTO;
import com.sistema_notas.sistema_notas.model.entities.Disciplina;
import com.sistema_notas.sistema_notas.repositories.DisciplinaRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class DisciplinaService {

    private final DisciplinaRepository disciplinaRepository;
    private final DisciplinaMapper disciplinaMapper;

    public DisciplinaResponseDTO salvar(DisciplinaRequestDTO disciplinaRequestDTO){
        Disciplina disciplina = disciplinaMapper.toEntity(disciplinaRequestDTO);
        Disciplina disciplinaSalva = disciplinaRepository.save(disciplina);

        return disciplinaMapper.toResponse(disciplinaSalva);
    }

    public List<DisciplinaResponseDTO> listarTodos(){
        return disciplinaRepository.findAll().stream()
                .map(disciplinaMapper::toResponse)
                .toList();
    }

    public DisciplinaResponseDTO buscar(Long id){
        Disciplina disciplina = disciplinaRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Disciplina nao encontrada"));

        return disciplinaMapper.toResponse(disciplina);
    }

    public DisciplinaResponseDTO atualizar(Long id, DisciplinaRequestDTO disciplinaRequestDTO){
        Disciplina disciplina = disciplinaRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Disciplina não encontrada"));

        disciplinaMapper.updateEntityFromDto(disciplinaRequestDTO,disciplina);

        return disciplinaMapper.toResponse(disciplinaRepository.save(disciplina));
    }

    public void excluir(Long id){
        if(!disciplinaRepository.existsById(id)){
            throw new RuntimeException("Disciplina não encontrada");
        }

        disciplinaRepository.deleteById(id);
    }

}
