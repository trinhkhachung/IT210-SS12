package com.re.session12_01;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class Session1201Application {

    public static void main(String[] args) {
        SpringApplication.run(Session1201Application.class, args);
        System.out.println("Hospital Web Service is ready on Embedded Tomcat!");
    }

}
