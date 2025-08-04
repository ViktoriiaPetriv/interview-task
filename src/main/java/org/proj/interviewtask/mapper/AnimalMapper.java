package org.proj.interviewtask.mapper;

import org.mapstruct.Mapper;
import org.proj.interviewtask.domain.Animal;
import org.proj.interviewtask.dto.AnimalDto;

import java.util.List;

@Mapper(componentModel = "spring")
public interface AnimalMapper {
    AnimalDto toDto(Animal animal);

    List<AnimalDto> toDtoList(List<Animal> animals);

}
