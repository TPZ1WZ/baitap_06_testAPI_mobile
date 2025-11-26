package com.example.demo.demo;

import org.springframework.context.annotation.Scope;
import org.springframework.context.annotation.ScopedProxyMode;
import org.springframework.stereotype.Component;
import org.springframework.web.context.WebApplicationContext;

import java.time.LocalDateTime;

@Component
@Scope(value = WebApplicationContext.SCOPE_REQUEST, proxyMode = ScopedProxyMode.TARGET_CLASS)
public class RequestScopeBean {
    
    private final String createdAt;
    
    public RequestScopeBean() {
        this.createdAt = LocalDateTime.now().toString();
        System.out.println("RequestScopeBean created at: " + createdAt);
    }
    
    public String getCreatedAt() {
        return createdAt;
    }
    
    public String getMessage() {
        return "Request Scope Bean - Created for this HTTP request at: " + createdAt;
    }
}
