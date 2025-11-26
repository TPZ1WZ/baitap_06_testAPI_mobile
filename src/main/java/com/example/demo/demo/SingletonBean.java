package com.example.demo.demo;

import org.springframework.context.annotation.Scope;
import org.springframework.stereotype.Component;

import java.time.LocalDateTime;

@Component
@Scope("singleton") // Mặc định - chỉ 1 instance duy nhất
public class SingletonBean {
    
    private final String createdAt;
    
    public SingletonBean() {
        this.createdAt = LocalDateTime.now().toString();
        System.out.println("SingletonBean created at: " + createdAt);
    }
    
    public String getCreatedAt() {
        return createdAt;
    }
    
    public String getMessage() {
        return "Singleton Bean - Created once at: " + createdAt;
    }
}
