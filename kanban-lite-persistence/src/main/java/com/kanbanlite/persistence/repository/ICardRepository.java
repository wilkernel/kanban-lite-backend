package com.kanbanlite.persistence.repository;

import com.kanbanlite.persistence.entity.Card;
import java.util.List;

public interface ICardRepository {
    Card findById(Long id);
    List<Card> findByListId(Long listId);
    Card save(Card card);
    void delete(Long id);
    String getNextPosition(Long listId);
} 