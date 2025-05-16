package com.kanbanlite.persistence.repository;

import com.kanbanlite.persistence.entity.Card;
import jakarta.ejb.Stateless;
import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import java.util.List;

@Stateless
public class CardRepository implements ICardRepository {
    
    @PersistenceContext
    private EntityManager em;
    
    public Card findById(Long id) {
        return em.find(Card.class, id);
    }
    
    public List<Card> findByListId(Long listId) {
        return em.createQuery("SELECT c FROM Card c WHERE c.list.id = :listId ORDER BY c.position", Card.class)
                .setParameter("listId", listId)
                .getResultList();
    }
    
    public Card save(Card card) {
        if (card.getId() == null) {
            em.persist(card);
            return card;
        } else {
            return em.merge(card);
        }
    }
    
    public void delete(Long id) {
        Card card = findById(id);
        if (card != null) {
            em.remove(card);
        }
    }
    
    public String getNextPosition(Long listId) {
        Card lastCard = em.createQuery("SELECT c FROM Card c WHERE c.list.id = :listId ORDER BY c.position DESC", Card.class)
                .setParameter("listId", listId)
                .setMaxResults(1)
                .getResultList()
                .stream()
                .findFirst()
                .orElse(null);
                
        if (lastCard == null) {
            return "a";
        }
        
        String lastPosition = lastCard.getPosition();
        return lastPosition + "a";
    }
} 