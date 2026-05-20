package com.example;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class Application {
    private static final Logger logger = LoggerFactory.getLogger(Application.class);

    public static void main(String[] args) {
        logger.info("Starting Java Application...");
        
        Calculator calc = new Calculator();
        int result = calc.add(5, 3);
        
        logger.info("5 + 3 = {}", result);
        System.out.println("Result: " + result);
    }
}