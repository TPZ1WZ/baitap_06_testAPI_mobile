package com.example.demo.demo;

import org.springframework.context.annotation.Scope;
import org.springframework.stereotype.Component;

import java.time.LocalDateTime;

@Component
@Scope("prototype") // Tạo instance mới mỗi lần request
public class PrototypeBean {
    
    private final String createdAt;
    
    public PrototypeBean() {
        this.createdAt = LocalDateTime.now().toString();
        System.out.println("PrototypeBean created at: " + createdAt);
    }
    
    public String getCreatedAt() {
        return createdAt;
    }
    
    public String getMessage() {
        return "Prototype Bean - Created at: " + createdAt;
    }
}
