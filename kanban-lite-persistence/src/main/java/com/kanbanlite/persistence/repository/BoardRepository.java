package com.kanbanlite.persistence.repository;

import com.kanbanlite.persistence.entity.Board;
import jakarta.ejb.Stateless;
import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import java.util.List;

@Stateless
public class BoardRepository implements IBoardRepository {
    
    @PersistenceContext
    private EntityManager em;
    
    public Board findById(Long id) {
        return em.find(Board.class, id);
    }
    
    public List<Board> findAll() {
        return em.createQuery("SELECT b FROM Board b ORDER BY b.id", Board.class)
                .getResultList();
    }
    
    public Board save(Board board) {
        if (board.getId() == null) {
            em.persist(board);
            return board;
        } else {
            return em.merge(board);
        }
    }
    
    public void delete(Long id) {
        Board board = findById(id);
        if (board != null) {
            em.remove(board);
        }
    }
} 