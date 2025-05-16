package com.kanbanlite.persistence.repository;

import com.kanbanlite.persistence.entity.KanbanList;
import java.util.List;

public interface IListRepository {
    KanbanList findById(Long id);
    List<KanbanList> findByBoardId(Long boardId);
    KanbanList save(KanbanList list);
    void delete(Long id);
    String getNextPosition(Long boardId);
} 