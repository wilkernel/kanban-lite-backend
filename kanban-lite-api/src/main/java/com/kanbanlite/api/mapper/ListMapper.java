package com.kanbanlite.api.mapper;

import com.kanbanlite.api.dto.ListDTO;
import com.kanbanlite.persistence.entity.KanbanList;
import java.time.ZonedDateTime;
import java.time.LocalDateTime;
import java.time.ZoneId;

public class ListMapper {
    
    public static ListDTO toDTO(KanbanList list) {
        if (list == null) {
            return null;
        }
        
        ListDTO dto = new ListDTO();
        dto.setId(list.getId());
        dto.setBoardId(list.getBoard() != null ? list.getBoard().getId() : null);
        dto.setTitle(list.getTitle());
        dto.setPosition(list.getPosition());
        dto.setCreatedAt(toZonedDateTime(list.getCreatedAt()));
        dto.setUpdatedAt(toZonedDateTime(list.getUpdatedAt()));
        return dto;
    }
    
    public static KanbanList toEntity(ListDTO dto) {
        if (dto == null) {
            return null;
        }
        
        KanbanList list = new KanbanList();
        list.setId(dto.getId());
        list.setTitle(dto.getTitle());
        list.setPosition(dto.getPosition());
        return list;
    }
    
    private static ZonedDateTime toZonedDateTime(LocalDateTime localDateTime) {
        return localDateTime != null ? localDateTime.atZone(ZoneId.systemDefault()) : null;
    }
} 