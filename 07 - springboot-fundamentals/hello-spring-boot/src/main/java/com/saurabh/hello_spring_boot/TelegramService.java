package com.saurabh.hello_spring_boot;

import org.springframework.boot.autoconfigure.condition.ConditionalOnProperties;
import org.springframework.stereotype.Component;

@Component
//@ConditionalOnProperties(value = {}) -> Gives more flexibility on dependecy injection
public class TelegramService implements NotificationServiceInter {
    @Override
    public void send(String title) {
        System.out.println("Sending Telegram Notification");
        System.out.println(title);
    }
}
