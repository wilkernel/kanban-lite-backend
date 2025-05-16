package com.kanbanlite.core.service;

import com.kanbanlite.persistence.entity.Card;
import com.kanbanlite.persistence.entity.KanbanList;
import com.kanbanlite.persistence.repository.ICardRepository;
import com.kanbanlite.persistence.repository.IListRepository;
import jakarta.ejb.Stateless;
import jakarta.inject.Inject;
import java.util.List;

@Stateless
public class CardService implements ICardService {
    
    @Inject
    private ICardRepository cardRepository;
    
    @Inject
    private IListRepository listRepository;
    
    public Card findById(Long id) {
        return cardRepository.findById(id);
    }
    
    public List<Card> findByListId(Long listId) {
        return cardRepository.findByListId(listId);
    }
    
    public Card create(Long listId, Card card) {
        KanbanList list = listRepository.findById(listId);
        if (list == null) {
            return null;
        }
        
        card.setList(list);
        card.setPosition(cardRepository.getNextPosition(listId));
        return cardRepository.save(card);
    }
    
    public Card update(Long id, Card card) {
        Card existingCard = findById(id);
        if (existingCard == null) {
            return null;
        }
        
        existingCard.setTitle(card.getTitle());
        existingCard.setContent(card.getContent());
        return cardRepository.save(existingCard);
    }
    
    public void delete(Long id) {
        cardRepository.delete(id);
    }
    
    public Card moveToList(Long cardId, Long newListId) {
        Card card = findById(cardId);
        KanbanList newList = listRepository.findById(newListId);
        
        if (card == null || newList == null) {
            return null;
        }
        
        card.setList(newList);
        card.setPosition(cardRepository.getNextPosition(newListId));
        return cardRepository.save(card);
    }
    
    public Card updatePosition(Long id, String newPosition) {
        Card card = findById(id);
        if (card == null) {
            return null;
        }
        
        card.setPosition(newPosition);
        return cardRepository.save(card);
    }
} 