package org.proj.interviewtask.mappers;

import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.Named;
import org.proj.interviewtask.dtos.GoatDto;
import org.proj.interviewtask.models.Goat;
import org.proj.interviewtask.models.Grass;
import org.proj.interviewtask.models.Lion;

import java.util.Collections;
import java.util.List;
import java.util.Objects;
import java.util.stream.Collectors;

@Mapper(componentModel = "spring")
public interface GoatMapper {
    @Mapping(target = "eatenByLionId", source = "eatenByLion", qualifiedByName = "lionToId")
    @Mapping(target = "eatenGrassIds", source = "eatenGrass", qualifiedByName = "grassToIds")
    GoatDto toDto(Goat goat);

    @Mapping(target = "eatenByLion", ignore = true)
    @Mapping(target = "eatenGrass", ignore = true)
    @Mapping(target = "consumed", ignore = true)
    Goat toEntity(GoatDto goatDto);

    List<GoatDto> toDtos(List<Goat> goats);
    List<Goat> toEntities(List<GoatDto> goatDtos);

    @Named("lionToId")
    default Long lionToId(Lion lion) {
        return lion != null ? lion.getId() : null;
    }

    @Named("grassToIds")
    default List<Long> grassToIds(List<Grass> grassList) {
        if (Objects.isNull(grassList)) return Collections.emptyList();
        return grassList.stream()
                .map(Grass::getId)
                .collect(Collectors.toList());
    }
}
