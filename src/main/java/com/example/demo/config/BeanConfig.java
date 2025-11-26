package com.example.demo.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

/**
 * Demo Spring IOC Container - Bean Configuration
 * Cách tạo Bean bằng @Configuration và @Bean
 */
@Configuration
public class BeanConfig {
    
    @Bean(name = "customBean")
    public String customBeanExample() {
        System.out.println("CustomBean được tạo bằng @Bean annotation");
        return "This is a custom bean created with @Bean";
    }
    
    @Bean
    public MessageService messageService() {
        return new MessageService("Hello from Bean Configuration!");
    }
    
    // Inner class để demo
    public static class MessageService {
        private final String message;
        
        public MessageService(String message) {
            this.message = message;
            System.out.println("MessageService Bean created with message: " + message);
        }
        
        public String getMessage() {
            return message;
        }
    }
}
