package com.saurabh.hello_spring_boot;

import jakarta.annotation.PostConstruct;
import jakarta.annotation.PreDestroy;
import org.springframework.stereotype.Component;

@Component
public class NotificationService {
    public void send(){
        System.out.println("Sending...");
    }

    @PostConstruct
    public void afterInit(){
        System.out.println("Before notification bean is used...");
    }

    @PreDestroy
    public void beforeDestroy(){
        System.out.println("Before destorying notification bean...");
    }
}
