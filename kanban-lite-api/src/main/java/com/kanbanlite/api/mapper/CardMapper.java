package com.kanbanlite.api.mapper;

import com.kanbanlite.api.dto.CardDTO;
import com.kanbanlite.persistence.entity.Card;
import java.time.ZoneId;
import java.time.ZonedDateTime;

public class CardMapper {
    
    public static CardDTO toDTO(Card card) {
        if (card == null) {
            return null;
        }
        
        CardDTO dto = new CardDTO();
        dto.setId(card.getId());
        dto.setListId(card.getList().getId());
        dto.setTitle(card.getTitle());
        dto.setContent(card.getContent());
        dto.setPosition(card.getPosition());
        dto.setCreatedAt(toZonedDateTime(card.getCreatedAt()));
        dto.setUpdatedAt(toZonedDateTime(card.getUpdatedAt()));
        return dto;
    }
    
    public static Card toEntity(CardDTO dto) {
        if (dto == null) {
            return null;
        }
        
        Card card = new Card();
        card.setId(dto.getId());
        card.setTitle(dto.getTitle());
        card.setContent(dto.getContent());
        card.setPosition(dto.getPosition());
        return card;
    }
    
    private static ZonedDateTime toZonedDateTime(java.time.LocalDateTime dateTime) {
        return dateTime != null ? dateTime.atZone(ZoneId.systemDefault()) : null;
    }
} 