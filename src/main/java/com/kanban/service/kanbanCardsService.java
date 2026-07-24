package com.kanban.service;

import com.kanban.dto.kanbanCardHistoryDto;
import com.kanban.dto.kanbanCardsDto;
import com.kanban.entity.kanbanCards;
import com.kanban.enums.PositionCardsEnum;
import com.kanban.mapper.kanbanCardsMapper;
import com.kanban.repository.kanbanCardsRepository;
import jakarta.inject.Singleton;
import jakarta.persistence.EntityNotFoundException;
import jakarta.transaction.Transactional;

import java.time.LocalDateTime;
import java.util.List;

@Singleton
public class kanbanCardsService {

    private final kanbanCardsRepository kanbanCardsRepository;
    private final kanbanCardsMapper kanbanCardsMapper;
    private final kanbanCardHistoryService kanbanCardHistoryService;

    public kanbanCardsService(kanbanCardsRepository kanbanCardsRepository, kanbanCardsMapper kanbanCardsMapper,
                              kanbanCardHistoryService kanbanCardHistoryService) {
        this.kanbanCardsRepository = kanbanCardsRepository;
        this.kanbanCardsMapper = kanbanCardsMapper;
        this.kanbanCardHistoryService = kanbanCardHistoryService;
    }

    @Transactional
    public kanbanCardsDto create(kanbanCardsDto dto) {
        kanbanCards entity = kanbanCardsMapper.toEntity(dto);
        LocalDateTime now = LocalDateTime.now();

        if (entity.getColumnId() == null) {
            throw new IllegalArgumentException(
                    "A coluna do card é obrigatória."
            );
        }

        entity.setCreatedAt(now);
        entity.setUpdatedAt(now);

        if (Long.valueOf(PositionCardsEnum.BACKLOG.getType())
                .equals(entity.getColumnId())) {
            entity.setBacklogAt(now);
        }

        kanbanCards savedEntity = kanbanCardsRepository.save(entity);

        kanbanCardHistoryDto history = getKanbanCardHistoryDto(savedEntity.getId(), dto.getColumnId(), savedEntity.getColumnId(), now);

        kanbanCardHistoryService.create(history);

        return kanbanCardsMapper.toDto(savedEntity);
    }

    public List<kanbanCardsDto> getAll() {
        return kanbanCardsRepository.findAll().stream()
                .map(kanbanCardsMapper::toDto)
                .toList();
    }

    public kanbanCardsDto getById(Long id) {
        return kanbanCardsRepository.findById(id)
                .map(kanbanCardsMapper::toDto)
                .orElseThrow(() -> new EntityNotFoundException("KanbanCard not found with id: " + id));
    }

    @Transactional
    public kanbanCardsDto update(Long id,kanbanCardsDto dto) {
        kanbanCards existingEntity = kanbanCardsRepository.findById(id)
                        .orElseThrow(() -> new EntityNotFoundException(
                                        "KanbanCard not found with id: " + id)
                        );

        kanbanCardsMapper.updateEntityFromDto(dto, existingEntity);

        existingEntity.setUpdatedAt(LocalDateTime.now());

        kanbanCards updatedEntity = kanbanCardsRepository.update(existingEntity);

        return kanbanCardsMapper.toDto(updatedEntity);
    }

    public void deleteById(Long id) {
        if (!kanbanCardsRepository.existsById(id)) {
            throw new EntityNotFoundException(
                    "KanbanCard not found with id: " + id
            );
        }
        kanbanCardsRepository.deleteById(id);
    }


    @Transactional
    public kanbanCardsDto move(Long cardId, Long newColumnId) {

        kanbanCards card = kanbanCardsRepository.findById(cardId)
                .orElseThrow(() ->
                        new EntityNotFoundException(
                                "KanbanCard not found with id: " + cardId
                        )
                );

        Long oldColumnId = card.getColumnId();

        if (oldColumnId.equals(newColumnId)) {
            return kanbanCardsMapper.toDto(card);
        }

        LocalDateTime movedAt = LocalDateTime.now();

        card.setColumnId(newColumnId);
        card.setUpdatedAt(movedAt);

        setColumnDateIfNull(newColumnId, card, movedAt);

        kanbanCards updatedCard = kanbanCardsRepository.update(card);

        kanbanCardHistoryDto history = getKanbanCardHistoryDto(cardId, newColumnId, oldColumnId, movedAt);

        kanbanCardHistoryService.create(history);

        return kanbanCardsMapper.toDto(updatedCard);
    }

    private static kanbanCardHistoryDto getKanbanCardHistoryDto(Long cardId, Long newColumnId, Long oldColumnId, LocalDateTime movedAt) {
        kanbanCardHistoryDto history = new kanbanCardHistoryDto();
        history.setCardId(cardId);
        history.setFromColumnId(oldColumnId);
        history.setToColumnId(newColumnId);
        history.setMovedAt(movedAt);
        return history;
    }

    private static void setColumnDateIfNull(Long newColumnId, kanbanCards card, LocalDateTime movedAt) {
        switch (PositionCardsEnum.getByType(newColumnId.intValue())) {

            case BACKLOG:
                if (card.getBacklogAt() == null) {
                    card.setBacklogAt(movedAt);
                }
                break;

            case TODO:
                if (card.getTodoAt() == null) {
                    card.setTodoAt(movedAt);
                }
                break;

            case DEVELOPMENT:
                if (card.getDevelopmentAt() == null) {
                    card.setDevelopmentAt(movedAt);
                }
                break;

            case DONE:
                if (card.getDoneAt() == null) {
                    card.setDoneAt(movedAt);
                }
                break;
        }
    }
}
