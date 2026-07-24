package com.kanban.mapper;

import com.kanban.dto.kanbanCardsDto;
import com.kanban.entity.kanbanCards;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.MappingTarget;
import org.mapstruct.NullValuePropertyMappingStrategy;

@Mapper(
        componentModel = "jakarta",
        nullValuePropertyMappingStrategy =
                NullValuePropertyMappingStrategy.IGNORE
)
public interface kanbanCardsMapper {

    kanbanCardsDto toDto(kanbanCards entity);

    kanbanCards toEntity(kanbanCardsDto dto);

    @Mapping(target = "id", ignore = true)
    @Mapping(target = "createdAt", ignore = true)
    @Mapping(target = "backlogAt", ignore = true)
    @Mapping(target = "todoAt", ignore = true)
    @Mapping(target = "developmentAt", ignore = true)
    @Mapping(target = "doneAt", ignore = true)
    @Mapping(target = "columnId", ignore = true)
    void updateEntityFromDto(
            kanbanCardsDto dto,
            @MappingTarget kanbanCards existingEntity
    );
}