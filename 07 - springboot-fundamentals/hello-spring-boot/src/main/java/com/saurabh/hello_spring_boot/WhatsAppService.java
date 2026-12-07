package com.saurabh.hello_spring_boot;

import org.springframework.context.annotation.Primary;
import org.springframework.stereotype.Component;

@Component
@Primary
public class WhatsAppService implements NotificationServiceInter {
    @Override
    public void send(String title) {
        System.out.println("Sending WhatsApp Notification");
        System.out.println(title);
    }
}
