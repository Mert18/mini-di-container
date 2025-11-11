package com.learning.example;

import com.learning.annotations.MyComponent;
import com.learning.annotations.MyInject;

@MyComponent
public class UserService {

    @MyInject
    private UserRepository userRepository;

    public void registerUser(String username) {
        System.out.println("\n--- UserService.registerUser() called ---");

        // We can use userRepository even though we NEVER created it!
        // Our container injected it for us
        userRepository.saveUser(username);

        String user = userRepository.findUser(username);
        System.out.println("Found: " + user);
    }

    public void showInjectedDependency() {
        System.out.println("UserService has userRepository: " + userRepository);
        System.out.println("Is it null? " + (userRepository == null ? "YES - FAILED!" : "NO - SUCCESS!"));
    }
}