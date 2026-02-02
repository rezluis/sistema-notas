package com.sistema_notas.sistema_notas.mapper;

import com.sistema_notas.sistema_notas.model.DTOs.request.EstudanteRequestDTO;
import com.sistema_notas.sistema_notas.model.DTOs.response.DisciplinaResponseResumoDTO;
import com.sistema_notas.sistema_notas.model.DTOs.response.EstudanteResponseDTO;
import com.sistema_notas.sistema_notas.model.entities.Disciplina;
import com.sistema_notas.sistema_notas.model.entities.Estudante;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.MappingTarget;

@Mapper(componentModel = "spring")
public interface EstudanteMapper {

    Estudante toEntity(EstudanteRequestDTO estudanteRequestDTO);

    @Mapping(source = "id", target = "id")
    EstudanteResponseDTO toResponse(Estudante estudante);

    @Mapping(target = "id", source = "id")
    @Mapping(target = "nome", source = "nomeDisciplina")
    DisciplinaResponseResumoDTO toResumo(Disciplina disciplina);

    void updateEntityFromDto(EstudanteRequestDTO request, @MappingTarget Estudante estudante);
}
