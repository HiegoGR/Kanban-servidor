package com.kanban.enums;

import lombok.Getter;

import java.util.Arrays;
import java.util.List;

@Getter
public enum PositionCardsEnum {
    BACKLOG(1, "Backlog"),
    TODO(2, "Todo"),
    DEVELOPMENT(3, "Development"),
    DONE(4, "Done");

    private final Integer type;
    private final String name;

    PositionCardsEnum(Integer type, String name) {
        this.type = type;
        this.name = name;
    }

    public static PositionCardsEnum getByType(Integer type) {
        for (PositionCardsEnum value : values()) {
            if (value.type.equals(type)) {
                return value;
            }
        }

        throw new IllegalArgumentException("Invalid position: " + type);
    }

    public static List<PositionCardsEnum> asList() {
        return Arrays.asList(values());
    }
}