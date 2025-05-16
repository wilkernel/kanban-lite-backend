package com.kanbanlite.core.service;

import com.kanbanlite.persistence.entity.Board;
import java.util.List;

public interface IBoardService {
    Board findById(Long id);
    List<Board> findAll();
    Board create(Board board);
    Board update(Long id, Board board);
    void delete(Long id);
} 