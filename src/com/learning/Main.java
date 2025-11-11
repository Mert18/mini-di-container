package com.learning;

import com.learning.container.SimpleContainer;
import com.learning.example.UserController;
import com.learning.example.UserService;

public class Main {

    public static void main(String[] args) throws Exception {
        System.out.println("╔════════════════════════════════════════╗");
        System.out.println("║  Mini Dependency Injection Container  ║");
        System.out.println("║  Understanding @Component & @Autowired ║");
        System.out.println("╚════════════════════════════════════════╝\n");

        // Create our container
        SimpleContainer container = new SimpleContainer();

        // THIS IS LIKE Spring Boot's @ComponentScan
        // It scans the package, finds @MyComponent classes, creates them, and injects dependencies
        container.scan("com.learning.example");

        // Get a bean from the container (like @Autowired or ApplicationContext.getBean())
        UserService userService = container.getBean(UserService.class);

        // Verify the injection worked
        userService.showInjectedDependency();

        // Use the service
        userService.registerUser("john_doe");

        // Get another bean with multiple dependencies
        UserController controller = container.getBean(UserController.class);
        controller.handleUserRegistration("jane_smith");

        System.out.println("\n╔════════════════════════════════════════╗");
        System.out.println("║          What just happened?           ║");
        System.out.println("╚════════════════════════════════════════╝");
        System.out.println("1. Container scanned for @MyComponent classes");
        System.out.println("2. Created instances of each class");
        System.out.println("3. Found fields with @MyInject");
        System.out.println("4. Injected the appropriate instances");
        System.out.println("5. You used the beans without 'new' keyword!");
        System.out.println("\nThis is EXACTLY what Spring does!\n");
    }
}