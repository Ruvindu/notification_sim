package com.mycompany.notification_sim;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.scheduling.annotation.EnableScheduling;

@SpringBootApplication
@EnableScheduling
public class NotificationSimApplication {

    public static void main(String[] args) {
        SpringApplication.run(NotificationSimApplication.class, args);
    }

}
