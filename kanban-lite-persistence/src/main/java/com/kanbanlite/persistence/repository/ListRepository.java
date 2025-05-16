package com.kanbanlite.persistence.repository;

import com.kanbanlite.persistence.entity.KanbanList;
import jakarta.ejb.Stateless;
import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import java.util.List;

@Stateless
public class ListRepository implements IListRepository {
    
    @PersistenceContext
    private EntityManager em;
    
    public KanbanList findById(Long id) {
        return em.find(KanbanList.class, id);
    }
    
    public List<KanbanList> findByBoardId(Long boardId) {
        return em.createQuery("SELECT l FROM KanbanList l WHERE l.board.id = :boardId ORDER BY l.position", KanbanList.class)
                .setParameter("boardId", boardId)
                .getResultList();
    }
    
    public KanbanList save(KanbanList list) {
        if (list.getId() == null) {
            em.persist(list);
            return list;
        } else {
            return em.merge(list);
        }
    }
    
    public void delete(Long id) {
        KanbanList list = findById(id);
        if (list != null) {
            em.remove(list);
        }
    }
    
    public String getNextPosition(Long boardId) {
        KanbanList lastList = em.createQuery("SELECT l FROM KanbanList l WHERE l.board.id = :boardId ORDER BY l.position DESC", KanbanList.class)
                .setParameter("boardId", boardId)
                .setMaxResults(1)
                .getResultList()
                .stream()
                .findFirst()
                .orElse(null);
                
        if (lastList == null) {
            return "a";
        }
        
        String lastPosition = lastList.getPosition();
        return lastPosition + "a";
    }
} 