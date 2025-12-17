package com.sangngo552004.service;

import org.springframework.stereotype.Service;

@Service
// KHÔNG có @CustomLog
public class UntouchedService {

    public String performAction(String input) {
        System.out.println("UntouchedService is running logic.");
        return "Clean Result for: " + input;
    }
}
