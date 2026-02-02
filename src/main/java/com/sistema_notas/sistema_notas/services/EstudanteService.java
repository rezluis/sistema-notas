package com.sistema_notas.sistema_notas.services;

import com.sistema_notas.sistema_notas.mapper.DisciplinaMapper;
import com.sistema_notas.sistema_notas.mapper.EstudanteMapper;
import com.sistema_notas.sistema_notas.model.DTOs.request.EstudanteRequestDTO;
import com.sistema_notas.sistema_notas.model.DTOs.response.EstudanteResponseDTO;
import com.sistema_notas.sistema_notas.model.entities.Disciplina;
import com.sistema_notas.sistema_notas.model.entities.Estudante;
import com.sistema_notas.sistema_notas.repositories.DisciplinaRepository;
import com.sistema_notas.sistema_notas.repositories.EstudanteRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class EstudanteService {

    private final EstudanteRepository estudanteRepository;
    private final DisciplinaRepository disciplinaRepository;
    private final EstudanteMapper estudanteMapper;
    private final DisciplinaMapper disciplinaMapper;

    public EstudanteResponseDTO salvar(EstudanteRequestDTO estudanteRequestDTO){
        Estudante estudante = estudanteMapper.toEntity(estudanteRequestDTO);
        Estudante estudanteSalvo = estudanteRepository.save(estudante);

        return estudanteMapper.toResponse(estudanteSalvo);
    }

    public List<EstudanteResponseDTO> listarTodos(){
        return estudanteRepository.findAll().stream()
                .map(estudanteMapper::toResponse)
                .toList();
    }

    public EstudanteResponseDTO buscar(Long id){
        Estudante estudante = estudanteRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Estudante não encontrado."));

        return estudanteMapper.toResponse(estudante);
    }

    public EstudanteResponseDTO atualizar(Long id, EstudanteRequestDTO estudanteRequestDTO){
        Estudante estudante = estudanteRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Estudante não encontrado."));

        estudanteMapper.updateEntityFromDto(estudanteRequestDTO, estudante);

        return estudanteMapper.toResponse(estudanteRepository.save(estudante));
    }

    public void excluir(Long id){
        if(!estudanteRepository.existsById(id)){
            throw new RuntimeException("Estudante não existe.");
        }
        estudanteRepository.deleteById(id);
    }

    public EstudanteResponseDTO matricular(Long idDisciplina, Long idEstudante){
        Disciplina disciplina = disciplinaRepository.findById(idDisciplina)
                .orElseThrow(() -> new RuntimeException("Disciplina não encontrada"));

        Estudante estudante = estudanteRepository.findById(idEstudante)
                .orElseThrow(() -> new RuntimeException("Estudante não encontrado"));


        estudante.adicionarDisciplina(disciplina);

        return estudanteMapper.toResponse(estudanteRepository.save(estudante));
    }
}
