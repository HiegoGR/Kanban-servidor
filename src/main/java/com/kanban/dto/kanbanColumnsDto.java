package com.kanban.dto;

import io.micronaut.core.annotation.Introspected;
import lombok.Getter;
import lombok.Setter;

@Introspected
@Setter
@Getter
public class kanbanColumnsDto {
    private Long id;
    private String title;
    private String description;
    private Integer position;
}
