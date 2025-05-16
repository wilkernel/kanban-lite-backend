package com.kanbanlite.api.mapper;

import com.kanbanlite.api.dto.BoardDTO;
import com.kanbanlite.persistence.entity.Board;
import java.time.ZonedDateTime;
import java.time.LocalDateTime;
import java.time.ZoneId;

public class BoardMapper {
    
    public static BoardDTO toDTO(Board board) {
        if (board == null) {
            return null;
        }
        
        BoardDTO dto = new BoardDTO();
        dto.setId(board.getId());
        dto.setTitle(board.getTitle());
        dto.setCreatedAt(toZonedDateTime(board.getCreatedAt()));
        dto.setUpdatedAt(toZonedDateTime(board.getUpdatedAt()));
        return dto;
    }
    
    public static Board toEntity(BoardDTO dto) {
        if (dto == null) {
            return null;
        }
        
        Board board = new Board();
        board.setId(dto.getId());
        board.setTitle(dto.getTitle());
        return board;
    }
    
    private static ZonedDateTime toZonedDateTime(LocalDateTime localDateTime) {
        return localDateTime != null ? localDateTime.atZone(ZoneId.systemDefault()) : null;
    }
} 