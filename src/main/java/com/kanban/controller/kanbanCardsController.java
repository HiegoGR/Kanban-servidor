package com.kanban.controller;

import com.kanban.dto.MoveCardDto;
import com.kanban.dto.kanbanCardsDto;
import com.kanban.service.kanbanCardsService;
import io.micronaut.http.HttpResponse;
import io.micronaut.http.annotation.*;

import java.util.List;

@Controller("${api.base-path}/cards/")
public class kanbanCardsController {

    private final kanbanCardsService kanbanCardsService;

    public kanbanCardsController(kanbanCardsService kanbanCardsService) {
        this.kanbanCardsService = kanbanCardsService;
    }

    @Get
    public HttpResponse<List<kanbanCardsDto>> getAll() {
        return HttpResponse.ok(kanbanCardsService.getAll());
    }

    @Get("/{id}")
    public HttpResponse<kanbanCardsDto> getById(@PathVariable Long id) {
        return HttpResponse.ok(kanbanCardsService.getById(id));
    }

    @Post
    public HttpResponse<kanbanCardsDto> create(@Body kanbanCardsDto dto) {
        return HttpResponse.created(kanbanCardsService.create(dto));
    }

    @Put("/{id}")
    public HttpResponse<kanbanCardsDto> update(@PathVariable Long id, @Body kanbanCardsDto dto) {
        return HttpResponse.ok(kanbanCardsService.update(id, dto));
    }

    @Patch("/{id}/move")
    public HttpResponse<kanbanCardsDto> move(@PathVariable Long id, @Body MoveCardDto dto) {
        return HttpResponse.ok(
                kanbanCardsService.move(id, dto.getColumnId())
        );
    }

    @Delete("/{id}")
    public HttpResponse<Void> delete(@PathVariable Long id) {
        kanbanCardsService.deleteById(id);
        return HttpResponse.noContent();
    }
}
