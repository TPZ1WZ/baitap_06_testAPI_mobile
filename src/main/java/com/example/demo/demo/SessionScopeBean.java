package com.example.demo.demo;

import org.springframework.context.annotation.Scope;
import org.springframework.context.annotation.ScopedProxyMode;
import org.springframework.stereotype.Component;
import org.springframework.web.context.WebApplicationContext;

import java.time.LocalDateTime;

@Component
@Scope(value = WebApplicationContext.SCOPE_SESSION, proxyMode = ScopedProxyMode.TARGET_CLASS)
public class SessionScopeBean {
    
    private final String createdAt;
    
    public SessionScopeBean() {
        this.createdAt = LocalDateTime.now().toString();
        System.out.println("SessionScopeBean created at: " + createdAt);
    }
    
    public String getCreatedAt() {
        return createdAt;
    }
    
    public String getMessage() {
        return "Session Scope Bean - Created for this session at: " + createdAt;
    }
}
