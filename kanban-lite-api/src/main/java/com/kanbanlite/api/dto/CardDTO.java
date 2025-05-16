package com.kanbanlite.api.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

public class CardDTO extends BaseDTO {
    @NotNull(message = "List ID is required")
    private Long listId;
    
    @NotBlank(message = "Title is required")
    @Size(min = 3, max = 100, message = "Title must be between 3 and 100 characters")
    private String title;
    
    @Size(max = 1000, message = "Content must not exceed 1000 characters")
    private String content;
    
    @NotBlank(message = "Position is required")
    private String position;
    
    public Long getListId() {
        return listId;
    }
    
    public void setListId(Long listId) {
        this.listId = listId;
    }
    
    public String getTitle() {
        return title;
    }
    
    public void setTitle(String title) {
        this.title = title;
    }
    
    public String getContent() {
        return content;
    }
    
    public void setContent(String content) {
        this.content = content;
    }
    
    public String getPosition() {
        return position;
    }
    
    public void setPosition(String position) {
        this.position = position;
    }
} 