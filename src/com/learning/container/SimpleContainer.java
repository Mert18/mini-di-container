package com.learning.container;

import com.learning.annotations.MyComponent;
import com.learning.annotations.MyInject;

import java.io.File;
import java.lang.reflect.Field;
import java.net.URL;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class SimpleContainer {
    private Map<Class<?>, Object> beans = new HashMap<>();

    public void scan(String basePackage) throws Exception {
        System.out.println("=== STEP 1: Scanning for @MyComponent classes ===");

        String path = basePackage.replace('.', '/');
        ClassLoader classLoader = Thread.currentThread().getContextClassLoader();
        URL resource = classLoader.getResource(path);

        if (resource == null) {
            throw new RuntimeException("Package not found: " + basePackage);
        }

        File directory = new File(resource.getFile());

        // Find all .class files in this directory
        List<Class<?>> classes = findClasses(directory, basePackage);

        // Create instances of classes with @MyComponent
        for (Class<?> clazz : classes) {
            if (clazz.isAnnotationPresent(MyComponent.class)) {
                System.out.println("  Found @MyComponent: " + clazz.getSimpleName());

                // Create instance using default constructor
                Object instance = clazz.getDeclaredConstructor().newInstance();

                // Store in our container
                beans.put(clazz, instance);
                System.out.println("  Created instance: " + instance);
            }
        }

        System.out.println("\n=== STEP 2: Injecting dependencies ===");

        // Now inject dependencies into all beans
        for (Object bean : beans.values()) {
            injectDependencies(bean);
        }

        System.out.println("\n=== Container initialization complete! ===\n");
    }

    private void injectDependencies(Object bean) throws Exception {
        Class<?> clazz = bean.getClass();
        System.out.println("  Checking " + clazz.getSimpleName() + " for @MyInject fields...");

        // Get all fields in this class
        Field[] fields = clazz.getDeclaredFields();

        for (Field field : fields) {
            if (field.isAnnotationPresent(MyInject.class)) {
                System.out.println("    Found @MyInject on field: " + field.getName());

                // Get the type of this field
                Class<?> fieldType = field.getType();

                // Find a bean of this type from our container
                Object dependency = beans.get(fieldType);

                if (dependency == null) {
                    throw new RuntimeException("No bean found for type: " + fieldType.getName());
                }

                // Make field accessible (even if private)
                field.setAccessible(true);

                // THIS IS THE INJECTION!
                field.set(bean, dependency);

                System.out.println("    Injected " + dependency.getClass().getSimpleName());
            }
        }
    }

    public <T> T getBean(Class<T> clazz) {
        return clazz.cast(beans.get(clazz));
    }

    private List<Class<?>> findClasses(File directory, String packageName) throws Exception {
        List<Class<?>> classes = new ArrayList<>();

        if (!directory.exists()) {
            return classes;
        }

        File[] files = directory.listFiles();
        if (files == null) {
            return classes;
        }

        for (File file : files) {
            if (file.isDirectory()) {
                classes.addAll(findClasses(file, packageName + "." + file.getName()));
            } else if (file.getName().endsWith(".class")) {
                String className = packageName + "." + file.getName().substring(0, file.getName().length() - 6);
                classes.add(Class.forName(className));
            }
        }

        return classes;
    }
}
