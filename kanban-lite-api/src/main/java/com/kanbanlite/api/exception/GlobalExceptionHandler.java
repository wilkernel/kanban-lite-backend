package com.kanbanlite.api.exception;

import jakarta.validation.ConstraintViolationException;
import jakarta.ws.rs.core.Response;
import jakarta.ws.rs.ext.ExceptionMapper;
import jakarta.ws.rs.ext.Provider;
import java.util.HashMap;
import java.util.Map;

@Provider
public class GlobalExceptionHandler implements ExceptionMapper<Exception> {
    
    @Override
    public Response toResponse(Exception exception) {
        Map<String, String> response = new HashMap<>();
        
        if (exception instanceof ResourceNotFoundException) {
            response.put("error", exception.getMessage());
            return Response.status(Response.Status.NOT_FOUND)
                    .entity(response)
                    .build();
        }
        
        if (exception instanceof ConstraintViolationException) {
            response.put("error", "Validation error");
            response.put("details", exception.getMessage());
            return Response.status(Response.Status.BAD_REQUEST)
                    .entity(response)
                    .build();
        }
        
        response.put("error", "Internal server error");
        response.put("message", exception.getMessage());
        return Response.status(Response.Status.INTERNAL_SERVER_ERROR)
                .entity(response)
                .build();
    }
} 