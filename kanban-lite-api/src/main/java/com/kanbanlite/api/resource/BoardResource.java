package com.kanbanlite.api.resource;

import com.kanbanlite.api.dto.BoardDTO;
import com.kanbanlite.api.exception.ResourceNotFoundException;
import com.kanbanlite.api.mapper.BoardMapper;
import com.kanbanlite.core.service.IBoardService;
import com.kanbanlite.persistence.entity.Board;
import jakarta.inject.Inject;
import jakarta.validation.Valid;
import jakarta.ws.rs.*;
import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.Response;
import java.util.List;
import java.util.stream.Collectors;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

@Path("/boards")
@Produces(MediaType.APPLICATION_JSON)
@Consumes(MediaType.APPLICATION_JSON)
public class BoardResource {
    
    private static final Logger logger = LoggerFactory.getLogger(BoardResource.class);
    
    @Inject
    private IBoardService boardService;
    
    @GET
    public List<BoardDTO> findAll() {
        logger.debug("Finding all boards");
        return boardService.findAll().stream()
                .map(BoardMapper::toDTO)
                .collect(Collectors.toList());
    }
    
    @GET
    @Path("/{id}")
    public BoardDTO findById(@PathParam("id") Long id) {
        logger.debug("Finding board with id: {}", id);
        Board board = boardService.findById(id);
        if (board == null) {
            logger.warn("Board not found with id: {}", id);
            throw new ResourceNotFoundException("Board", id);
        }
        return BoardMapper.toDTO(board);
    }
    
    @POST
    public Response create(@Valid BoardDTO boardDTO) {
        logger.debug("Creating new board: {}", boardDTO.getTitle());
        Board board = BoardMapper.toEntity(boardDTO);
        Board createdBoard = boardService.create(board);
        logger.info("Created board with id: {}", createdBoard.getId());
        return Response.status(Response.Status.CREATED)
                .entity(BoardMapper.toDTO(createdBoard))
                .build();
    }
    
    @PUT
    @Path("/{id}")
    public BoardDTO update(@PathParam("id") Long id, @Valid BoardDTO boardDTO) {
        logger.debug("Updating board with id: {}", id);
        Board board = BoardMapper.toEntity(boardDTO);
        Board updatedBoard = boardService.update(id, board);
        if (updatedBoard == null) {
            logger.warn("Board not found with id: {}", id);
            throw new ResourceNotFoundException("Board", id);
        }
        logger.info("Updated board with id: {}", id);
        return BoardMapper.toDTO(updatedBoard);
    }
    
    @DELETE
    @Path("/{id}")
    public Response delete(@PathParam("id") Long id) {
        logger.debug("Deleting board with id: {}", id);
        boardService.delete(id);
        logger.info("Deleted board with id: {}", id);
        return Response.noContent().build();
    }
} 