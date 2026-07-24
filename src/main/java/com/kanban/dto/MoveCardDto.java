package com.kanban.dto;

import io.micronaut.serde.annotation.Serdeable;
import lombok.Getter;
import lombok.Setter;

@Setter
@Getter
@Serdeable
public class MoveCardDto {
    private Long columnId;
}
