package com.java8.examples.lambda;

import com.java8.examples.model.Person;
import java.util.*;
import java.util.function.*;

/**
 * Demonstrates Lambda Expressions - one of the most important features of Java
 * 8
 * Lambda expressions provide a clear and concise way to represent one method
 * interface using an expression
 */
public class LambdaExpressions {

    /**
     * Example 1: Basic Lambda Expression with Runnable
     */
    public void basicLambdaExample() {
        System.out.println("=== Basic Lambda Expression ===");

        // Traditional way using anonymous inner class
        Runnable traditionalRunnable = new Runnable() {
            @Override
            public void run() {
                System.out.println("Hello from traditional anonymous class!");
            }
        };

        // Lambda expression way
        Runnable lambdaRunnable = () -> System.out.println("Hello from lambda expression!");

        // Execute both
        traditionalRunnable.run();
        lambdaRunnable.run();
    }

    /**
     * Example 2: Lambda with parameters
     */
    public void lambdaWithParameters() {
        System.out.println("\n=== Lambda with Parameters ===");

        // Single parameter
        Consumer<String> greet = name -> System.out.println("Hello, " + name + "!");
        greet.accept("Java 8");

        // Multiple parameters
        BinaryOperator<Integer> add = (a, b) -> a + b;
        System.out.println("Sum: " + add.apply(5, 3));

        // With explicit types
        BinaryOperator<Integer> multiply = (Integer a, Integer b) -> a * b;
        System.out.println("Product: " + multiply.apply(4, 6));
    }

    /**
     * Example 3: Lambda with collections
     */
    public void lambdaWithCollections() {
        System.out.println("\n=== Lambda with Collections ===");

        List<String> names = Arrays.asList("Alice", "Bob", "Charlie", "Diana");

        // Traditional way
        System.out.println("Traditional forEach:");
        for (String name : names) {
            System.out.println(name);
        }

        // Lambda way
        System.out.println("Lambda forEach:");
        names.forEach(name -> System.out.println(name));

        // Even more concise with method reference
        System.out.println("Method reference forEach:");
        names.forEach(name -> System.out.println(name));
    }

    /**
     * Example 4: Lambda with Comparator
     */
    public void lambdaWithComparator() {
        System.out.println("\n=== Lambda with Comparator ===");

        List<Person> people = Arrays.asList(
                new Person("Alice", 25, "New York", null, 50000),
                new Person("Bob", 30, "London", null, 60000),
                new Person("Charlie", 22, "Paris", null, 45000));

        // Traditional way
        Collections.sort(people, new Comparator<Person>() {
            @Override
            public int compare(Person p1, Person p2) {
                return p1.getName().compareTo(p2.getName());
            }
        });

        // Lambda way
        people.sort((p1, p2) -> p1.getName().compareTo(p2.getName()));

        // Even more concise
        people.sort(Comparator.comparing(Person::getName));

        people.forEach(person -> System.out.println(person));
    }

    /**
     * Example 5: Lambda with Predicate
     */
    public void lambdaWithPredicate() {
        System.out.println("\n=== Lambda with Predicate ===");

        List<Integer> numbers = Arrays.asList(1, 2, 3, 4, 5, 6, 7, 8, 9, 10);

        // Traditional way
        List<Integer> evenNumbers = new ArrayList<>();
        for (Integer number : numbers) {
            if (number % 2 == 0) {
                evenNumbers.add(number);
            }
        }

        // Lambda way with Predicate
        Predicate<Integer> isEven = n -> n % 2 == 0;
        List<Integer> evenNumbersLambda = new ArrayList<>();
        numbers.forEach(n -> {
            if (isEven.test(n)) {
                evenNumbersLambda.add(n);
            }
        });

        System.out.println("Even numbers: " + evenNumbersLambda);
    }

    /**
     * Example 6: Lambda with Function
     */
    public void lambdaWithFunction() {
        System.out.println("\n=== Lambda with Function ===");

        List<String> words = Arrays.asList("hello", "world", "java", "lambda");

        // Traditional way
        List<String> upperCaseWords = new ArrayList<>();
        for (String word : words) {
            upperCaseWords.add(word.toUpperCase());
        }

        // Lambda way with Function
        Function<String, String> toUpperCase = s -> s.toUpperCase();
        List<String> upperCaseWordsLambda = new ArrayList<>();
        words.forEach(word -> upperCaseWordsLambda.add(toUpperCase.apply(word)));

        System.out.println("Uppercase words: " + upperCaseWordsLambda);
    }

    /**
     * Example 7: Lambda with Supplier
     */
    public void lambdaWithSupplier() {
        System.out.println("\n=== Lambda with Supplier ===");

        // Supplier that generates random numbers
        Supplier<Double> randomSupplier = () -> Math.random();

        System.out.println("Random numbers:");
        for (int i = 0; i < 5; i++) {
            System.out.println(randomSupplier.get());
        }
    }

    /**
     * Example 8: Lambda with multiple statements
     */
    public void lambdaWithMultipleStatements() {
        System.out.println("\n=== Lambda with Multiple Statements ===");

        List<Integer> numbers = Arrays.asList(1, 2, 3, 4, 5);

        // Lambda with multiple statements (use curly braces)
        numbers.forEach(n -> {
            int square = n * n;
            System.out.println("Number: " + n + ", Square: " + square);
        });
    }

    /**
     * Example 9: Lambda with exception handling
     */
    public void lambdaWithExceptionHandling() {
        System.out.println("\n=== Lambda with Exception Handling ===");

        List<String> numbers = Arrays.asList("1", "2", "abc", "4", "5");

        numbers.forEach(n -> {
            try {
                int value = Integer.parseInt(n);
                System.out.println("Parsed value: " + value);
            } catch (NumberFormatException e) {
                System.out.println("Invalid number: " + n);
            }
        });
    }

    /**
     * Example 10: Lambda with custom functional interface
     */
    public void lambdaWithCustomFunctionalInterface() {
        System.out.println("\n=== Lambda with Custom Functional Interface ===");

        Calculator add = (a, b) -> a + b;
        Calculator subtract = (a, b) -> a - b;
        Calculator multiply = (a, b) -> a * b;

        System.out.println("Addition: " + add.calculate(10, 5));
        System.out.println("Subtraction: " + subtract.calculate(10, 5));
        System.out.println("Multiplication: " + multiply.calculate(10, 5));
    }

    // Custom functional interface
    @FunctionalInterface
    interface Calculator {
        int calculate(int a, int b);
    }

    /**
     * Run all lambda examples
     */
    public void runAllExamples() {
        basicLambdaExample();
        lambdaWithParameters();
        lambdaWithCollections();
        lambdaWithComparator();
        lambdaWithPredicate();
        lambdaWithFunction();
        lambdaWithSupplier();
        lambdaWithMultipleStatements();
        lambdaWithExceptionHandling();
        lambdaWithCustomFunctionalInterface();
    }
}
