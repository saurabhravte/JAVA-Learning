package com.saurabh.hello_spring_boot;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Scope;

@Configuration
public class AppConfig {
    @Bean
    @Scope("prototype")
    NotificationService notificationService(){
        // custom logic before
        System.out.println("Before making notification service logic.");
        return new NotificationService();
    }
}
