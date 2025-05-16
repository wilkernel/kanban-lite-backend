package com.kanbanlite.core.service;

import com.kanbanlite.persistence.entity.Card;
import java.util.List;

public interface ICardService {
    Card findById(Long id);
    List<Card> findByListId(Long listId);
    Card create(Long listId, Card card);
    Card update(Long id, Card card);
    void delete(Long id);
    Card moveToList(Long cardId, Long newListId);
    Card updatePosition(Long id, String newPosition);
} 