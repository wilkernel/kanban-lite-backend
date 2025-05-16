package com.kanbanlite.api.resource;

import com.kanbanlite.api.dto.CardDTO;
import com.kanbanlite.api.exception.ResourceNotFoundException;
import com.kanbanlite.api.mapper.CardMapper;
import com.kanbanlite.core.service.ICardService;
import com.kanbanlite.persistence.entity.Card;
import jakarta.inject.Inject;
import jakarta.validation.Valid;
import jakarta.ws.rs.*;
import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.Response;
import java.util.List;
import java.util.stream.Collectors;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

@Path("/cards")
@Produces(MediaType.APPLICATION_JSON)
@Consumes(MediaType.APPLICATION_JSON)
public class CardResource {
    
    private static final Logger logger = LoggerFactory.getLogger(CardResource.class);
    
    @Inject
    private ICardService cardService;
    
    @GET
    @Path("/list/{listId}")
    public List<CardDTO> findByListId(@PathParam("listId") Long listId) {
        logger.debug("Finding cards for list with id: {}", listId);
        return cardService.findByListId(listId).stream()
                .map(CardMapper::toDTO)
                .collect(Collectors.toList());
    }
    
    @GET
    @Path("/{id}")
    public CardDTO findById(@PathParam("id") Long id) {
        logger.debug("Finding card with id: {}", id);
        Card card = cardService.findById(id);
        if (card == null) {
            logger.warn("Card not found with id: {}", id);
            throw new ResourceNotFoundException("Card", id);
        }
        return CardMapper.toDTO(card);
    }
    
    @POST
    public Response create(@Valid CardDTO cardDTO) {
        logger.debug("Creating new card: {} for list: {}", cardDTO.getTitle(), cardDTO.getListId());
        Card card = CardMapper.toEntity(cardDTO);
        Card createdCard = cardService.create(cardDTO.getListId(), card);
        logger.info("Created card with id: {}", createdCard.getId());
        return Response.status(Response.Status.CREATED)
                .entity(CardMapper.toDTO(createdCard))
                .build();
    }
    
    @PUT
    @Path("/{id}")
    public CardDTO update(@PathParam("id") Long id, @Valid CardDTO cardDTO) {
        logger.debug("Updating card with id: {}", id);
        Card card = CardMapper.toEntity(cardDTO);
        Card updatedCard = cardService.update(id, card);
        if (updatedCard == null) {
            logger.warn("Card not found with id: {}", id);
            throw new ResourceNotFoundException("Card", id);
        }
        logger.info("Updated card with id: {}", id);
        return CardMapper.toDTO(updatedCard);
    }
    
    @PUT
    @Path("/{id}/move")
    public CardDTO moveToList(@PathParam("id") Long id, @QueryParam("listId") Long listId) {
        logger.debug("Moving card with id: {} to list: {}", id, listId);
        Card movedCard = cardService.moveToList(id, listId);
        if (movedCard == null) {
            logger.warn("Card not found with id: {}", id);
            throw new ResourceNotFoundException("Card", id);
        }
        logger.info("Moved card with id: {} to list: {}", id, listId);
        return CardMapper.toDTO(movedCard);
    }
    
    @PUT
    @Path("/{id}/position")
    public CardDTO updatePosition(@PathParam("id") Long id, @QueryParam("position") String position) {
        logger.debug("Updating position of card with id: {} to: {}", id, position);
        Card updatedCard = cardService.updatePosition(id, position);
        if (updatedCard == null) {
            logger.warn("Card not found with id: {}", id);
            throw new ResourceNotFoundException("Card", id);
        }
        logger.info("Updated position of card with id: {}", id);
        return CardMapper.toDTO(updatedCard);
    }
    
    @DELETE
    @Path("/{id}")
    public Response delete(@PathParam("id") Long id) {
        logger.debug("Deleting card with id: {}", id);
        cardService.delete(id);
        logger.info("Deleted card with id: {}", id);
        return Response.noContent().build();
    }
} 