package com.re.session12_04;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

@Component
public class Components implements CommandLineRunner {
    @Value("${hospital.name}")
    private String name;

    @Value("${hospital.hotline}")
    private String hotline;


    @Override
    public void run(String... args) throws Exception {
        System.out.println("Name: " + name);
        System.out.println("Hotline: "+ hotline);
    }
}
