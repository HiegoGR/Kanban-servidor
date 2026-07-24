package com.kanban.entity;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

import java.sql.Timestamp;
import java.time.LocalDateTime;

/**
 * Representa a tabela que guarda o estado atual de um card no sistema Kanban.
 * <p>
 * Esta classe mapeia os detalhes dos cards, incluindo títulos, descrições,
 * atribuídos, prioridade, a coluna atual, e as datas em que o card passou para
 * diferentes estágios do fluxo de Kanban.
 * <p>
 * Exemplo de uso:
 * <ul>
 *   <li>Card: Criar tela de login</li>
 *   <li>Coluna atual: Em desenvolvimento</li>
 *   <li>Responsável: Fulano XPTO</li>
 *   <li>Criado em: 31/05/2026</li>
 *   <li>Data Backlog: 31/05/2026</li>
 *   <li>Data Para fazer: 01/06/2026</li>
 *   <li>Data Em desenvolvimento: 02/06/2026</li>
 *   <li>Data Finalizado: vazio</li>
 * </ul>
 */

@Setter
@Getter
@Entity
@Table(name = "cards")
public class kanbanCards {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(length = 150, nullable = false)
    private String title;

    @Column(length = 255)
    private String description;

    @Column(columnDefinition = "TEXT")
    private String details;

    @Column(name = "assigned_to", length = 100)
    private String assignedTo;

    @Column(length = 20, nullable = false)
    private String priority;

    @Column(name = "column_id", nullable = false)
    private Long columnId;

    @Column(name = "created_at", nullable = false)
    private LocalDateTime createdAt;

    @Column(name = "updated_at", nullable = false)
    private LocalDateTime updatedAt;

    @Column(name = "backlog_at")
    private LocalDateTime backlogAt;

    @Column(name = "todo_at")
    private LocalDateTime todoAt;

    @Column(name = "development_at")
    private LocalDateTime developmentAt;

    @Column(name = "done_at")
    private LocalDateTime doneAt;
}
