package com.learning.example;

import com.learning.annotations.MyComponent;

@MyComponent
public class UserRepository {

    public String findUser(String username) {
        return "User: " + username + " says im here";
    }

    public void saveUser(String username) {
        System.out.println("Saving user: " + username + " to database");
    }
}