package com.kanbanlite.core.service;

import com.kanbanlite.persistence.entity.Board;
import com.kanbanlite.persistence.repository.IBoardRepository;
import jakarta.ejb.Stateless;
import jakarta.inject.Inject;
import java.util.List;

@Stateless
public class BoardService implements IBoardService {
    
    @Inject
    private IBoardRepository boardRepository;
    
    @Override
    public List<Board> findAll() {
        return boardRepository.findAll();
    }
    
    @Override
    public Board findById(Long id) {
        return boardRepository.findById(id);
    }
    
    @Override
    public Board create(Board board) {
        return boardRepository.save(board);
    }
    
    @Override
    public Board update(Long id, Board board) {
        Board existingBoard = findById(id);
        if (existingBoard != null) {
            board.setId(id);
            return boardRepository.save(board);
        }
        return null;
    }
    
    @Override
    public void delete(Long id) {
        boardRepository.delete(id);
    }
} 