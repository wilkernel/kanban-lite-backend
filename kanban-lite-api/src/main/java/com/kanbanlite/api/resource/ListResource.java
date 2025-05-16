package com.kanbanlite.api.resource;

import com.kanbanlite.api.dto.ListDTO;
import com.kanbanlite.api.exception.ResourceNotFoundException;
import com.kanbanlite.api.mapper.ListMapper;
import com.kanbanlite.core.service.IListService;
import com.kanbanlite.persistence.entity.KanbanList;
import jakarta.inject.Inject;
import jakarta.validation.Valid;
import jakarta.ws.rs.*;
import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.Response;
import java.util.List;
import java.util.stream.Collectors;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

@Path("/lists")
@Produces(MediaType.APPLICATION_JSON)
@Consumes(MediaType.APPLICATION_JSON)
public class ListResource {
    
    private static final Logger logger = LoggerFactory.getLogger(ListResource.class);
    
    @Inject
    private IListService listService;
    
    @GET
    @Path("/board/{boardId}")
    public List<ListDTO> findByBoardId(@PathParam("boardId") Long boardId) {
        logger.debug("Finding lists for board with id: {}", boardId);
        return listService.findByBoardId(boardId).stream()
                .map(ListMapper::toDTO)
                .collect(Collectors.toList());
    }
    
    @GET
    @Path("/{id}")
    public ListDTO findById(@PathParam("id") Long id) {
        logger.debug("Finding list with id: {}", id);
        KanbanList list = listService.findById(id);
        if (list == null) {
            logger.warn("List not found with id: {}", id);
            throw new ResourceNotFoundException("List", id);
        }
        return ListMapper.toDTO(list);
    }
    
    @POST
    public Response create(@Valid ListDTO listDTO) {
        logger.debug("Creating new list: {} for board: {}", listDTO.getTitle(), listDTO.getBoardId());
        KanbanList list = ListMapper.toEntity(listDTO);
        KanbanList createdList = listService.create(listDTO.getBoardId(), list);
        logger.info("Created list with id: {}", createdList.getId());
        return Response.status(Response.Status.CREATED)
                .entity(ListMapper.toDTO(createdList))
                .build();
    }
    
    @PUT
    @Path("/{id}")
    public ListDTO update(@PathParam("id") Long id, @Valid ListDTO listDTO) {
        logger.debug("Updating list with id: {}", id);
        KanbanList list = ListMapper.toEntity(listDTO);
        KanbanList updatedList = listService.update(id, list);
        if (updatedList == null) {
            logger.warn("List not found with id: {}", id);
            throw new ResourceNotFoundException("List", id);
        }
        logger.info("Updated list with id: {}", id);
        return ListMapper.toDTO(updatedList);
    }
    
    @PUT
    @Path("/{id}/position")
    public ListDTO updatePosition(@PathParam("id") Long id, @QueryParam("position") String position) {
        logger.debug("Updating position of list with id: {} to: {}", id, position);
        KanbanList updatedList = listService.updatePosition(id, position);
        if (updatedList == null) {
            logger.warn("List not found with id: {}", id);
            throw new ResourceNotFoundException("List", id);
        }
        logger.info("Updated position of list with id: {}", id);
        return ListMapper.toDTO(updatedList);
    }
    
    @DELETE
    @Path("/{id}")
    public Response delete(@PathParam("id") Long id) {
        logger.debug("Deleting list with id: {}", id);
        listService.delete(id);
        logger.info("Deleted list with id: {}", id);
        return Response.noContent().build();
    }

    @POST
    @Path("/boards/{boardId}/lists")
    @Consumes(MediaType.APPLICATION_JSON)
    @Produces(MediaType.APPLICATION_JSON)
    public Response createList(@PathParam("boardId") Long boardId, KanbanList list) {
        KanbanList createdList = listService.create(boardId, list);
        return Response.ok(createdList).build();
    }
} 