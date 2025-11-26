package com.example.demo.controller;

import com.example.demo.config.BeanConfig;
import com.example.demo.demo.*;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import org.springframework.context.ApplicationContext;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.HashMap;
import java.util.Map;

/**
 * Controller demo Spring IOC Container và Bean Scope
 */
@RestController
@RequestMapping("/api/demo")
@RequiredArgsConstructor
@Tag(name = "Bean Scope Demo", description = "Demo Spring IOC Container và Bean Scopes")
public class BeanScopeController {
    
    private final ApplicationContext applicationContext;
    private final SingletonBean singletonBean;
    private final RequestScopeBean requestScopeBean;
    private final SessionScopeBean sessionScopeBean;
    
    @GetMapping("/singleton")
    @Operation(summary = "Demo Singleton Scope", 
               description = "Singleton Bean - chỉ tạo 1 instance duy nhất. Gọi nhiều lần sẽ trả về cùng 1 object")
    public ResponseEntity<Map<String, Object>> testSingleton() {
        // Lấy Bean từ ApplicationContext
        SingletonBean bean1 = applicationContext.getBean(SingletonBean.class);
        SingletonBean bean2 = applicationContext.getBean(SingletonBean.class);
        SingletonBean bean3 = singletonBean; // Inject qua constructor
        
        Map<String, Object> response = new HashMap<>();
        response.put("description", "Singleton Scope - Only ONE instance in Spring Container");
        response.put("bean1_createdAt", bean1.getCreatedAt());
        response.put("bean2_createdAt", bean2.getCreatedAt());
        response.put("bean3_createdAt", bean3.getCreatedAt());
        response.put("bean1_equals_bean2", bean1 == bean2);
        response.put("bean1_equals_bean3", bean1 == bean3);
        response.put("message", "All beans have same createdAt - They are the SAME instance!");
        
        return ResponseEntity.ok(response);
    }
    
    @GetMapping("/prototype")
    @Operation(summary = "Demo Prototype Scope", 
               description = "Prototype Bean - tạo instance MỚI mỗi lần request. Mỗi lần gọi getBean() sẽ tạo object mới")
    public ResponseEntity<Map<String, Object>> testPrototype() {
        // Mỗi lần getBean sẽ tạo instance mới
        PrototypeBean bean1 = applicationContext.getBean(PrototypeBean.class);
        PrototypeBean bean2 = applicationContext.getBean(PrototypeBean.class);
        PrototypeBean bean3 = applicationContext.getBean(PrototypeBean.class);
        
        Map<String, Object> response = new HashMap<>();
        response.put("description", "Prototype Scope - NEW instance each time");
        response.put("bean1_createdAt", bean1.getCreatedAt());
        response.put("bean2_createdAt", bean2.getCreatedAt());
        response.put("bean3_createdAt", bean3.getCreatedAt());
        response.put("bean1_equals_bean2", bean1 == bean2);
        response.put("bean2_equals_bean3", bean2 == bean3);
        response.put("message", "All beans have DIFFERENT createdAt - They are DIFFERENT instances!");
        
        return ResponseEntity.ok(response);
    }
    
    @GetMapping("/request-scope")
    @Operation(summary = "Demo Request Scope", 
               description = "Request Scope - tạo 1 instance cho mỗi HTTP request. Cùng 1 request thì dùng chung instance")
    public ResponseEntity<Map<String, Object>> testRequestScope() {
        // Trong cùng 1 HTTP request, Bean sẽ giống nhau
        RequestScopeBean bean1 = requestScopeBean;
        RequestScopeBean bean2 = applicationContext.getBean(RequestScopeBean.class);
        
        Map<String, Object> response = new HashMap<>();
        response.put("description", "Request Scope - ONE instance per HTTP request");
        response.put("bean1_createdAt", bean1.getCreatedAt());
        response.put("bean2_createdAt", bean2.getCreatedAt());
        response.put("bean1_equals_bean2", bean1 == bean2);
        response.put("message", "Same request = Same instance. Try calling this API multiple times, each call will have different createdAt!");
        
        return ResponseEntity.ok(response);
    }
    
    @GetMapping("/session-scope")
    @Operation(summary = "Demo Session Scope", 
               description = "Session Scope - tạo 1 instance cho mỗi HTTP session. Cùng session thì dùng chung instance")
    public ResponseEntity<Map<String, Object>> testSessionScope() {
        // Trong cùng 1 HTTP session, Bean sẽ giống nhau
        SessionScopeBean bean1 = sessionScopeBean;
        SessionScopeBean bean2 = applicationContext.getBean(SessionScopeBean.class);
        
        Map<String, Object> response = new HashMap<>();
        response.put("description", "Session Scope - ONE instance per HTTP session");
        response.put("bean1_createdAt", bean1.getCreatedAt());
        response.put("bean2_createdAt", bean2.getCreatedAt());
        response.put("bean1_equals_bean2", bean1 == bean2);
        response.put("message", "Same session = Same instance. Open in Incognito mode to see different session!");
        
        return ResponseEntity.ok(response);
    }
    
    @GetMapping("/custom-bean")
    @Operation(summary = "Demo @Bean annotation", 
               description = "Demo cách tạo Bean bằng @Configuration và @Bean")
    public ResponseEntity<Map<String, Object>> testCustomBean() {
        // Lấy Bean theo tên
        String customBean = (String) applicationContext.getBean("customBean");
        BeanConfig.MessageService messageService = applicationContext.getBean(BeanConfig.MessageService.class);
        
        Map<String, Object> response = new HashMap<>();
        response.put("description", "Demo @Bean annotation in @Configuration class");
        response.put("customBean_value", customBean);
        response.put("messageService_message", messageService.getMessage());
        response.put("message", "These beans were created using @Bean in BeanConfig.java");
        
        return ResponseEntity.ok(response);
    }
    
    @GetMapping("/all-scopes")
    @Operation(summary = "Demo tất cả Bean Scopes", 
               description = "So sánh tất cả các loại Bean Scope trong 1 request")
    public ResponseEntity<Map<String, Object>> testAllScopes() {
        Map<String, Object> response = new HashMap<>();
        
        // Singleton
        SingletonBean s1 = applicationContext.getBean(SingletonBean.class);
        SingletonBean s2 = applicationContext.getBean(SingletonBean.class);
        
        // Prototype
        PrototypeBean p1 = applicationContext.getBean(PrototypeBean.class);
        PrototypeBean p2 = applicationContext.getBean(PrototypeBean.class);
        
        // Request
        RequestScopeBean r1 = requestScopeBean;
        RequestScopeBean r2 = applicationContext.getBean(RequestScopeBean.class);
        
        // Session
        SessionScopeBean sess1 = sessionScopeBean;
        SessionScopeBean sess2 = applicationContext.getBean(SessionScopeBean.class);
        
        response.put("singleton", Map.of(
            "bean1_createdAt", s1.getCreatedAt(),
            "bean2_createdAt", s2.getCreatedAt(),
            "are_same", s1 == s2,
            "explanation", "Singleton: Always same instance"
        ));
        
        response.put("prototype", Map.of(
            "bean1_createdAt", p1.getCreatedAt(),
            "bean2_createdAt", p2.getCreatedAt(),
            "are_same", p1 == p2,
            "explanation", "Prototype: Always different instances"
        ));
        
        response.put("request", Map.of(
            "bean1_createdAt", r1.getCreatedAt(),
            "bean2_createdAt", r2.getCreatedAt(),
            "are_same", r1 == r2,
            "explanation", "Request: Same instance within same HTTP request"
        ));
        
        response.put("session", Map.of(
            "bean1_createdAt", sess1.getCreatedAt(),
            "bean2_createdAt", sess2.getCreatedAt(),
            "are_same", sess1 == sess2,
            "explanation", "Session: Same instance within same HTTP session"
        ));
        
        return ResponseEntity.ok(response);
    }
}
