package com.kanbanlite.api.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import java.util.ArrayList;
import java.util.List;

public class BoardDTO extends BaseDTO {
    @NotBlank(message = "Title is required")
    @Size(min = 3, max = 100, message = "Title must be between 3 and 100 characters")
    private String title;
    private List<ListDTO> lists = new ArrayList<>();
    
    public String getTitle() {
        return title;
    }
    
    public void setTitle(String title) {
        this.title = title;
    }
    
    public List<ListDTO> getLists() {
        return lists;
    }
    
    public void setLists(List<ListDTO> lists) {
        this.lists = lists;
    }
} 