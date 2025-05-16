package com.kanbanlite.api.config;

import jakarta.ws.rs.ApplicationPath;
import jakarta.ws.rs.core.Application;
import java.util.Set;
import java.util.HashSet;
import com.fasterxml.jackson.jakarta.rs.json.JacksonJsonProvider;
import com.kanbanlite.api.resource.BoardResource;
import com.kanbanlite.api.resource.ListResource;
import com.kanbanlite.api.resource.CardResource;

@ApplicationPath("/api")
public class ApplicationConfig extends Application {
    @Override
    public Set<Class<?>> getClasses() {
        Set<Class<?>> resources = new HashSet<>();
        resources.add(JacksonJsonProvider.class);
        resources.add(BoardResource.class);
        resources.add(ListResource.class);
        resources.add(CardResource.class);
        return resources;
    }
} 