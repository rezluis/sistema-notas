package com.sistema_notas.sistema_notas.mapper;

import com.sistema_notas.sistema_notas.model.DTOs.request.DisciplinaRequestDTO;
import com.sistema_notas.sistema_notas.model.DTOs.response.DisciplinaResponseDTO;
import com.sistema_notas.sistema_notas.model.DTOs.response.DisciplinaResponseResumoDTO;
import com.sistema_notas.sistema_notas.model.entities.Disciplina;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.MappingTarget;

@Mapper(componentModel = "spring")
public interface DisciplinaMapper {

    @Mapping(target = "nomeDisciplina", source = "nome")
    @Mapping(target = "nomeProfessor", source = "professor")
    @Mapping(target = "departamento", source = "departamento")
    @Mapping(target = "id", ignore = true)
    @Mapping(target = "notas", ignore = true)
    Disciplina toEntity(DisciplinaRequestDTO disciplinaRequestDTO);

    @Mapping(target = "id", source = "id")
    DisciplinaResponseDTO toResponse(Disciplina disciplina);

    void updateEntityFromDto(DisciplinaRequestDTO request, @MappingTarget Disciplina disciplina);
}
