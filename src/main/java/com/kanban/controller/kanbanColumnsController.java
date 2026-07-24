package com.kanban.controller;

import com.kanban.dto.kanbanColumnsDto;
import com.kanban.service.kanbanColumnsService;
import io.micronaut.http.HttpResponse;
import io.micronaut.http.annotation.*;

import java.util.List;

@Controller("${api.base-path}/columns/")
public class kanbanColumnsController {

    private final kanbanColumnsService kanbanColumnsService;

    public kanbanColumnsController(kanbanColumnsService kanbanColumnsService) {
        this.kanbanColumnsService = kanbanColumnsService;
    }

    @Get
    public HttpResponse<List<kanbanColumnsDto>> getAll() {
        return HttpResponse.ok(kanbanColumnsService.getAll());
    }

    @Get("/{id}")
    public HttpResponse<kanbanColumnsDto> getById(@PathVariable Long id) {
        return HttpResponse.ok(kanbanColumnsService.getById(id));
    }

    @Put("/update-all")
    public HttpResponse<List<kanbanColumnsDto>> updateAll(@Body List<kanbanColumnsDto> dtos) {
        return HttpResponse.ok(kanbanColumnsService.updateAll(dtos));
    }

    @Put("/{id}")
    public HttpResponse<kanbanColumnsDto> update(@PathVariable Long id, @Body kanbanColumnsDto dto) {
        return HttpResponse.ok(kanbanColumnsService.update(id, dto));
    }

    @Post
    public HttpResponse<kanbanColumnsDto> create(@Body kanbanColumnsDto dto) {
        return HttpResponse.created(kanbanColumnsService.create(dto));
    }

    @Delete("/{id}")
    public HttpResponse<Void> delete(@PathVariable Long id) {
        kanbanColumnsService.deleteById(id);
        return HttpResponse.noContent();
    }

}
