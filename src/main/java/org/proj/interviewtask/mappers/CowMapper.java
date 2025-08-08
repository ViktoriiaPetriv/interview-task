package org.proj.interviewtask.mappers;

import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.Named;
import org.proj.interviewtask.dtos.CowDto;
import org.proj.interviewtask.models.Cow;
import org.proj.interviewtask.models.Grass;
import org.proj.interviewtask.models.Lion;

import java.util.Collections;
import java.util.List;
import java.util.Objects;
import java.util.stream.Collectors;

@Mapper(componentModel = "spring")
public interface CowMapper {
    @Mapping(target = "eatenByLionId", source = "eatenByLion", qualifiedByName = "lionToId")
    @Mapping(target = "eatenGrassIds", source = "eatenGrass", qualifiedByName = "grassToIds")
    CowDto toDto(Cow cow);

    @Mapping(target = "eatenByLion", ignore = true)
    @Mapping(target = "eatenGrass", ignore = true)
    @Mapping(target = "consumed", ignore = true)
    Cow toEntity(CowDto cowDto);

    List<CowDto> toDtos(List<Cow> cows);
    List<Cow> toEntities(List<CowDto> cowDtos);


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
