package com.sangngo552004;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import com.sangngo552004.service.MyBusinessService;
import com.sangngo552004.service.UntouchedService;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;

@SpringBootApplication
public class App 
{
    public static void main(String[] args) {
        SpringApplication.run(App.class, args);
    }
    @Bean
    public CommandLineRunner runner(MyBusinessService logService, UntouchedService untouchedService) {
        return args -> {

            // --- Test 1: Service có @CustomLog ---
            System.out.println("\n--- Test 1: Service có @CustomLog (Successful Call) ---");
            String result = logService.performAction("hello starter");
            System.out.println("Demo Result 1: " + result);

            System.out.println("\n--- Test 2: Service có @CustomLog (Error Call) ---");
            try {
                logService.throwError();
            } catch (Exception e) {
                System.out.println("Demo caught error: " + e.getMessage());
            }

            // --- Test 3: Service KHÔNG có @CustomLog ---
            System.out.println("\n--- Test 3: Service KHÔNG có @CustomLog ---");
            String cleanResult = untouchedService.performAction("no proxy");
            System.out.println("Demo Result 3: " + cleanResult);
        };
    }
}
