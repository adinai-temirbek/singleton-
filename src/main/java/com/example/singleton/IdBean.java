package com.example.singleton;


import org.springframework.stereotype.Component;
import org.springframework.context.annotation.Scope;

import java.util.UUID;

@Component
@Scope("prototype")
public class IdBean {
    private final String id = UUID.randomUUID().toString();
    public String getId() { return id; }
}

