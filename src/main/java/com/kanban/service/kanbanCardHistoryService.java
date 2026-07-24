package com.kanban.service;

import com.kanban.entity.kanbanCardHistory;
import com.kanban.dto.kanbanCardHistoryDto;
import com.kanban.mapper.kanbanCardHistoryMapper;
import com.kanban.repository.kanbanCardHistoryRepository;
import jakarta.inject.Singleton;
import jakarta.persistence.EntityNotFoundException;

import java.util.List;

@Singleton
public class kanbanCardHistoryService {
    private final kanbanCardHistoryRepository kanbanCardHistoryRepository;
    private final kanbanCardHistoryMapper kanbanCardHistoryMapper;
    
    public kanbanCardHistoryService(kanbanCardHistoryRepository kanbanCardHistoryRepository, kanbanCardHistoryMapper kanbanCardHistoryMapper) {
        this.kanbanCardHistoryRepository = kanbanCardHistoryRepository;
        this.kanbanCardHistoryMapper = kanbanCardHistoryMapper;
    }
    
    public kanbanCardHistoryDto create(kanbanCardHistoryDto dto) {
        kanbanCardHistory entity = kanbanCardHistoryMapper.toEntity(dto);
        kanbanCardHistory savedEntity = kanbanCardHistoryRepository.save(entity);
        return kanbanCardHistoryMapper.toDto(savedEntity);
    }

    public List<kanbanCardHistoryDto> getAll() {
        return kanbanCardHistoryRepository.findAll().stream()
                .map(kanbanCardHistoryMapper::toDto)
                .toList();
    }
    
    public kanbanCardHistoryDto getById(Long id) {
        return kanbanCardHistoryRepository.findById(id)
                .map(kanbanCardHistoryMapper::toDto)
                .orElseThrow(() -> new EntityNotFoundException("KanbanCardHistory not found with id: " + id));
    }
    
    public kanbanCardHistoryDto update(Long id, kanbanCardHistoryDto dto) {
        kanbanCardHistory existingEntity = kanbanCardHistoryRepository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("KanbanCardHistory not found with id: " + id));

        existingEntity.setCardId(dto.getCardId());
        existingEntity.setFromColumnId(dto.getFromColumnId());
        existingEntity.setToColumnId(dto.getToColumnId());
        existingEntity.setMovedAt(dto.getMovedAt());

        kanbanCardHistory updatedEntity = kanbanCardHistoryRepository.update(existingEntity);
        return kanbanCardHistoryMapper.toDto(updatedEntity);
    }

    public void deleteById(Long id) {
        if (!kanbanCardHistoryRepository.existsById(id)) {
            throw new EntityNotFoundException(
                    "KanbanCard not found with id: " + id
            );
        }
        kanbanCardHistoryRepository.deleteById(id);
    }


}
