package com.kanbanlite.persistence.entity;

import jakarta.persistence.*;
import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "boards")
public class Board extends BaseEntity {
    
    @Column(nullable = false)
    private String title;
    
    @OneToMany(mappedBy = "board", cascade = CascadeType.ALL, orphanRemoval = true)
    @OrderBy("position ASC")
    private List<KanbanList> lists = new ArrayList<>();
    
    public String getTitle() {
        return title;
    }
    
    public void setTitle(String title) {
        this.title = title;
    }
    
    public List<KanbanList> getLists() {
        return lists;
    }
    
    public void setLists(List<KanbanList> lists) {
        this.lists = lists;
    }
    
    public void addList(KanbanList list) {
        lists.add(list);
        list.setBoard(this);
    }
    
    public void removeList(KanbanList list) {
        lists.remove(list);
        list.setBoard(null);
    }
} 