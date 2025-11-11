package com.learning.example;

import com.learning.annotations.MyComponent;
import com.learning.annotations.MyInject;

@MyComponent
public class UserController {

    @MyInject
    private UserService userService;

    @MyInject
    private NotificationService notificationService;

    public void handleUserRegistration(String username) {
        System.out.println("\n=== UserController handling registration ===");

        // Use BOTH injected services
        userService.registerUser(username);
        notificationService.sendNotification("New user registered: " + username);
    }
}
