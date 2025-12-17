package com.sangngo552004.service;

import com.sangngo552004.annotation.CustomLog; // Import từ Starter
import org.springframework.stereotype.Service;

@Service
@CustomLog
public class MyBusinessService {

    public String performAction(String input) {
        String result = "Processed: " + input.toUpperCase();
        return result;
    }

    public void throwError() {
        throw new RuntimeException("Simulated business error");
    }
}
