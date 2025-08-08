package org.proj.interviewtask.mappers;

import org.mapstruct.Mapper;
import org.proj.interviewtask.dtos.LionDto;
import org.proj.interviewtask.models.Lion;

import java.util.List;

@Mapper(componentModel = "spring")
public interface LionMapper {

    LionDto toDto(Lion lion);
    Lion toEntity(LionDto lionDto);

    List<LionDto> toDtos(List<Lion> lions);
    List<Lion> toEntities(List<LionDto> lionDtos);
}
