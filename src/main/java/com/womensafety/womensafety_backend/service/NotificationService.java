package com.womensafety.womensafety_backend.service;

import org.springframework.stereotype.Service;

@Service
public class NotificationService {

    public void sendSMS(String phone, String message) {
        System.out.println("SMS sent to " + phone + ": " + message);
    }

    public void sendEmail(String email, String message) {
        System.out.println("Email sent to " + email + ": " + message);
    }
}
