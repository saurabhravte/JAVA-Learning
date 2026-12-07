package com.saurabh.hello_spring_boot;

import org.springframework.stereotype.Component;

@Component
public class TelegramService implements NotificationServiceInter {
    @Override
    public void send(String title) {
        System.out.println("Sending Telegram Notification");
        System.out.println(title);
    }
}
