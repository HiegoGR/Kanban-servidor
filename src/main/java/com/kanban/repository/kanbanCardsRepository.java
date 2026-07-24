package com.kanban.repository;

import com.kanban.entity.kanbanCards;
import io.micronaut.data.annotation.Repository;
import io.micronaut.data.repository.CrudRepository;

@Repository
public interface kanbanCardsRepository extends CrudRepository<kanbanCards, Long> {

}
