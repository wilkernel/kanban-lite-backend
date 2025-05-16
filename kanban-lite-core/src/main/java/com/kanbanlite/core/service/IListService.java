package com.kanbanlite.core.service;

import com.kanbanlite.persistence.entity.KanbanList;
import java.util.List;

public interface IListService {
    KanbanList findById(Long id);
    List<KanbanList> findByBoardId(Long boardId);
    KanbanList create(Long boardId, KanbanList list);
    KanbanList update(Long id, KanbanList list);
    void delete(Long id);
    KanbanList updatePosition(Long id, String newPosition);
} 