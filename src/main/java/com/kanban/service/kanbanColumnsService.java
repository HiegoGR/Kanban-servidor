package com.kanban.service;

import com.kanban.dto.kanbanColumnsDto;
import com.kanban.entity.kanbanColumns;
import com.kanban.mapper.kanbanColumnsMapper;
import com.kanban.repository.kanbanColumnsRepository;
import jakarta.inject.Singleton;
import jakarta.persistence.EntityNotFoundException;
import lombok.extern.slf4j.Slf4j;

import java.util.List;
import java.util.Objects;

@Slf4j
@Singleton
public class kanbanColumnsService {

    private final kanbanColumnsRepository kanbanColumnsRepository;
    private final kanbanColumnsMapper kanbanColumnsMapper;

    public kanbanColumnsService(kanbanColumnsRepository kanbanColumnsRepository, kanbanColumnsMapper kanbanColumnsMapper) {
        this.kanbanColumnsRepository = kanbanColumnsRepository;
        this.kanbanColumnsMapper = kanbanColumnsMapper;
    }
    
    public kanbanColumnsDto getById(Long id) {
        return kanbanColumnsRepository.findById(id)
                .map(kanbanColumnsMapper::toDto)
                .orElseThrow(()-> new EntityNotFoundException("kanbanColumns not found with id: " + id));
    }
    
    public List<kanbanColumnsDto> getAll() {
        return kanbanColumnsRepository.findAll().stream()
                .map(kanbanColumnsMapper::toDto)
                .toList();
    }

    public kanbanColumnsDto create(kanbanColumnsDto dto) {
        kanbanColumns entity = kanbanColumnsMapper.toEntity(dto);
        kanbanColumns savedEntity = kanbanColumnsRepository.save(entity);
        return kanbanColumnsMapper.toDto(savedEntity);
    }
    
    public kanbanColumnsDto update(Long id, kanbanColumnsDto dto) {
        kanbanColumnsDto existis = getById(id);
        
        existis.setPosition(dto.getPosition());
        existis.setTitle(dto.getTitle());
        existis.setDescription(dto.getDescription());

        kanbanColumns update = kanbanColumnsMapper.toEntity(existis);
        return kanbanColumnsMapper.toDto(kanbanColumnsRepository.update(update));
    }

    public List<kanbanColumnsDto> updateAll(List<kanbanColumnsDto> dtos) {
        return dtos.stream()
                .map(dto -> {
                    if (kanbanColumnsRepository.findById(dto.getId()).isEmpty()) {
                        log.error("Error: kanbanColumn not found with id: {}", dto.getId());
                        return null;
                    }
                    return update(dto.getId(), dto);
                })
                .filter(Objects::nonNull)
                .toList();
    }

    public void deleteById(Long id) {
        if (!kanbanColumnsRepository.existsById(id)) {
            throw new EntityNotFoundException(
                    "KanbanCard not found with id: " + id
            );
        }

        kanbanColumnsRepository.deleteById(id);
    }

}
