package com.saurabh.hello_spring_boot;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class HelloSpringBootApplication implements CommandLineRunner {
//	@Autowired
//	NotificationService notificationService1;

//	@Autowired
//	NotificationService notificationService2;

	@Autowired
	NotificationServiceInter notificationService;


	public static void main(String[] args) {
		SpringApplication.run(HelloSpringBootApplication.class, args);
	}

//	@Override
//	public void run(String... args) throws Exception {
//		System.out.println(notificationService1.hashCode());
//		System.out.println(notificationService2.hashCode());
//	}

	@Override
	public void run(String... args) throws Exception {
//		notificationService = new WhatsAppService();
		notificationService.send("Stream is live...");
	}

}
