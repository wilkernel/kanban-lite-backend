package com.kanbanlite.persistence.repository;

import com.kanbanlite.persistence.entity.Board;
import java.util.List;

public interface IBoardRepository {
    Board findById(Long id);
    List<Board> findAll();
    Board save(Board board);
    void delete(Long id);
} 