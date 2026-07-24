package com.kanban.mapper;

import com.kanban.dto.kanbanCardHistoryDto;
import com.kanban.entity.kanbanCardHistory;
import org.mapstruct.Mapper;

@Mapper(componentModel = "jsr330")
public interface kanbanCardHistoryMapper {
    kanbanCardHistoryDto toDto(kanbanCardHistory entity);
    kanbanCardHistory toEntity(kanbanCardHistoryDto dto);
}
