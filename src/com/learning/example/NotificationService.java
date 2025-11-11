package com.learning.example;

import com.learning.annotations.MyComponent;

@MyComponent
public class NotificationService {

    public void sendNotification(String message) {
        System.out.println("📧 Sending notification: " + message);
    }
}