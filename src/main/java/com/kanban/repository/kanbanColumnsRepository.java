package com.kanban.repository;

import com.kanban.entity.kanbanColumns;
import io.micronaut.data.annotation.Repository;
import io.micronaut.data.repository.CrudRepository;

@Repository
public interface kanbanColumnsRepository extends CrudRepository<kanbanColumns, Long> {

}
