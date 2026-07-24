package com.kanban.repository;

import com.kanban.entity.kanbanCardHistory;
import io.micronaut.data.annotation.Repository;
import io.micronaut.data.repository.CrudRepository;

@Repository
public interface kanbanCardHistoryRepository extends CrudRepository<kanbanCardHistory, Long> {

}
