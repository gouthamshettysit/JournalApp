package com.example.myFirstProject.service;

import org.junit.jupiter.api.Disabled;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

@SpringBootTest

public class EmailServiceTests {
    @Autowired
    EmailService emailService;


    @Test
    void sendEMail(){
        emailService.sendMail("shettygoutham277@gmail.com","Spring Boot",
                "Man your spring boot can send messages");
    }
}
