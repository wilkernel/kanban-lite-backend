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
    
    public Board findById(Long id) {
        return boardRepository.findById(id);
    }
    
    public List<Board> findAll() {
        return boardRepository.findAll();
    }
    
    public Board create(Board board) {
        return boardRepository.save(board);
    }
    
    public Board update(Long id, Board board) {
        Board existingBoard = findById(id);
        if (existingBoard == null) {
            return null;
        }
        
        existingBoard.setTitle(board.getTitle());
        return boardRepository.save(existingBoard);
    }
    
    public void delete(Long id) {
        boardRepository.delete(id);
    }
} 