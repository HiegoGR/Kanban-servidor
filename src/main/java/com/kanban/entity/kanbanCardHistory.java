package com.kanban.entity;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

import java.sql.Timestamp;
import java.time.LocalDateTime;


/**
 * Representa o histórico das movimentações de um card no sistema Kanban.
 * <p>
 * Cada instância desta classe guarda o registro de uma mudança de status
 * (coluna) de um card, indicando de qual coluna ele foi movido,
 * para qual coluna ele foi enviado e o momento da movimentação.
 * <p>
 * Exemplo de movimentações:
 * <ul>
 *   <li>Criação do card → Backlog</li>
 *   <li>Backlog → Para fazer</li>
 *   <li>Para fazer → Em desenvolvimento</li>
 *   <li>Em desenvolvimento → Finalizado</li>
 * </ul>
 */

@Setter
@Getter
@Entity
@Table(name = "card_history")
public class kanbanCardHistory {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "card_id", nullable = false)
    private Long cardId;

    @Column(name = "from_column_id")
    private Long fromColumnId;

    @Column(name = "to_column_id", nullable = false)
    private Long toColumnId;

    @Column(name = "moved_at", nullable = false)
    private LocalDateTime movedAt;

}
