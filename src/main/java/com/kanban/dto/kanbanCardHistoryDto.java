package com.kanban.dto;

import io.micronaut.serde.annotation.Serdeable;
import lombok.Getter;
import lombok.Setter;

import java.time.LocalDateTime;

@Serdeable
@Setter
@Getter
public class kanbanCardHistoryDto {
    private Long id;
    private Long cardId;
    private Long fromColumnId;
    private Long toColumnId;
    private LocalDateTime movedAt;
}
