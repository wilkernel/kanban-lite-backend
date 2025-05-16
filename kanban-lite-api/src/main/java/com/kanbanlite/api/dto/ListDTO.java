package com.kanbanlite.api.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import java.util.ArrayList;
import java.util.List;

public class ListDTO extends BaseDTO {
    @NotNull(message = "Board ID is required")
    private Long boardId;
    
    @NotBlank(message = "Title is required")
    @Size(min = 3, max = 100, message = "Title must be between 3 and 100 characters")
    private String title;
    
    @NotBlank(message = "Position is required")
    private String position;
    
    private List<CardDTO> cards = new ArrayList<>();
    
    public Long getBoardId() {
        return boardId;
    }
    
    public void setBoardId(Long boardId) {
        this.boardId = boardId;
    }
    
    public String getTitle() {
        return title;
    }
    
    public void setTitle(String title) {
        this.title = title;
    }
    
    public String getPosition() {
        return position;
    }
    
    public void setPosition(String position) {
        this.position = position;
    }
    
    public List<CardDTO> getCards() {
        return cards;
    }
    
    public void setCards(List<CardDTO> cards) {
        this.cards = cards;
    }
} 