package com.kanbanlite.core.service;

import com.kanbanlite.persistence.entity.Board;
import com.kanbanlite.persistence.entity.KanbanList;
import com.kanbanlite.persistence.repository.IListRepository;
import com.kanbanlite.persistence.repository.IBoardRepository;
import jakarta.ejb.Stateless;
import jakarta.inject.Inject;
import java.util.List;

@Stateless
public class ListService implements IListService {
    
    @Inject
    private IListRepository listRepository;
    
    @Inject
    private IBoardRepository boardRepository;
    
    public KanbanList findById(Long id) {
        return listRepository.findById(id);
    }
    
    public List<KanbanList> findByBoardId(Long boardId) {
        return listRepository.findByBoardId(boardId);
    }
    
    public KanbanList create(Long boardId, KanbanList list) {
        Board board = boardRepository.findById(boardId);
        if (board == null) {
            return null;
        }
        list.setBoard(board);
        list.setPosition(listRepository.getNextPosition(boardId));
        return listRepository.save(list);
    }
    
    public KanbanList update(Long id, KanbanList list) {
        KanbanList existingList = findById(id);
        if (existingList != null) {
            list.setId(id);
            return listRepository.save(list);
        }
        return null;
    }
    
    public void delete(Long id) {
        listRepository.delete(id);
    }
    
    public KanbanList updatePosition(Long id, String position) {
        KanbanList list = findById(id);
        if (list != null) {
            list.setPosition(position);
            return listRepository.save(list);
        }
        return null;
    }
} 