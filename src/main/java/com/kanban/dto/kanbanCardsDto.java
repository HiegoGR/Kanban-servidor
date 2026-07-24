package com.kanban.dto;

import io.micronaut.serde.annotation.Serdeable;
import lombok.Getter;
import lombok.Setter;
import java.time.LocalDateTime;

@Serdeable
@Setter
@Getter
public class kanbanCardsDto {
    private Long id;
    private String title;
    private String description;
    private String details;
    private String assignedTo;
    private String priority;
    private Long columnId;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;
    private LocalDateTime backlogAt;
    private LocalDateTime todoAt;
    private LocalDateTime developmentAt;
    private LocalDateTime doneAt;
}
