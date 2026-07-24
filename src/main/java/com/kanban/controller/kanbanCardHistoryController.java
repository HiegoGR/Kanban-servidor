package com.kanban.controller;

import com.kanban.dto.kanbanCardHistoryDto;
import com.kanban.entity.kanbanCardHistory;
import com.kanban.service.kanbanCardHistoryService;
import io.micronaut.http.HttpResponse;
import io.micronaut.http.annotation.*;

import java.util.List;


@Controller("${api.base-path}/card-history/")
public class kanbanCardHistoryController {

    private final kanbanCardHistoryService kanbanCardHistoryService;

    public kanbanCardHistoryController(kanbanCardHistoryService kanbanCardHistoryService) {
        this.kanbanCardHistoryService = kanbanCardHistoryService;
    }

    @Get
    public HttpResponse<List<kanbanCardHistoryDto>> getAll() {
        return HttpResponse.ok(kanbanCardHistoryService.getAll());
    }

    @Get("/{id}")
    public HttpResponse<kanbanCardHistoryDto> getById(@PathVariable Long id) {
        return HttpResponse.ok(kanbanCardHistoryService.getById(id));
    }

    @Post
    public HttpResponse<kanbanCardHistoryDto> create(@Body kanbanCardHistoryDto dto) {
        return HttpResponse.created(kanbanCardHistoryService.create(dto));
    }

    @Put("/{id}")
    public HttpResponse<kanbanCardHistoryDto> update(@PathVariable Long id, @Body kanbanCardHistoryDto dto) {
        return HttpResponse.ok(kanbanCardHistoryService.update(id, dto));
    }

    @Delete("/{id}")
    public HttpResponse<Void> delete(@PathVariable Long id) {
        kanbanCardHistoryService.deleteById(id);
        return HttpResponse.noContent();
    }
}
