package com.kanban.mapper;

import com.kanban.dto.kanbanColumnsDto;
import com.kanban.entity.kanbanColumns;
import org.mapstruct.Mapper;

@Mapper(componentModel = "jsr330")
public interface kanbanColumnsMapper {
    kanbanColumnsDto toDto(kanbanColumns entity);
    kanbanColumns toEntity(kanbanColumnsDto dto);
}
