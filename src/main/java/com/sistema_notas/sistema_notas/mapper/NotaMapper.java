package com.sistema_notas.sistema_notas.mapper;

import com.sistema_notas.sistema_notas.model.DTOs.request.NotaRequestDTO;
import com.sistema_notas.sistema_notas.model.DTOs.response.NotaResponseDTO;
import com.sistema_notas.sistema_notas.model.entities.Nota;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.MappingTarget;

@Mapper(componentModel = "spring")
public interface NotaMapper {


    Nota toEntity(NotaRequestDTO notaRequestDTO);

    @Mapping(source = "id", target = "id")
    NotaResponseDTO toResponse(Nota nota);

    void updateFromEntityFromDto(NotaRequestDTO request, @MappingTarget Nota nota);
}
