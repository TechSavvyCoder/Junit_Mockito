package com.example.junitexample;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class JUnitExampleApplication {

    public static void main(String[] args) {
        ComputeWage obj = new ComputeWage();
        obj.acceptData();
        obj.computeWage();
        obj.displayWage();

        SpringApplication.run(JUnitExampleApplication.class, args);
    }

}
