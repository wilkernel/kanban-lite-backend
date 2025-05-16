package com.kanbanlite.persistence.entity;

import jakarta.persistence.*;

@Entity
@Table(name = "cards")
public class Card extends BaseEntity {
    
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "list_id", nullable = false)
    private KanbanList list;
    
    @Column(nullable = false)
    private String title;
    
    @Column
    private String content;
    
    @Column(nullable = false)
    private String position;
    
    public KanbanList getList() {
        return list;
    }
    
    public void setList(KanbanList list) {
        this.list = list;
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