package com.java8.examples.defaultmethods;

import java.util.*;
import java.util.function.*;

/**
 * Demonstrates Default Methods - methods in interfaces that have implementation
 * Default methods allow adding new functionality to existing interfaces without
 * breaking existing implementations
 */
public class DefaultMethods {

    /**
     * Example 1: Basic Default Method
     */
    public void basicDefaultMethod() {
        System.out.println("=== Basic Default Method ===");

        // Implementation using lambda
        Calculator calculator = (a, b) -> a - b;

        // Using abstract method
        System.out.println("Subtraction: " + calculator.calculate(10, 5));

        // Using default methods
        System.out.println("Addition: " + calculator.add(10, 5));
        System.out.println("Multiplication: " + calculator.multiply(10, 5));
    }

    /**
     * Example 2: Default Method with Multiple Implementations
     */
    public void defaultMethodWithMultipleImplementations() {
        System.out.println("\n=== Default Method with Multiple Implementations ===");

        class Car implements Vehicle {
            @Override
            public void start() {
                System.out.println("Car started");
            }

            @Override
            public void honk() {
                System.out.println("Car honk: Honk honk!");
            }
        }

        class Motorcycle implements Vehicle {
            @Override
            public void start() {
                System.out.println("Motorcycle started");
            }
        }

        Car car = new Car();
        car.start();
        car.stop();
        car.honk();

        Motorcycle motorcycle = new Motorcycle();
        motorcycle.start();
        motorcycle.stop();
        motorcycle.honk();
    }

    /**
     * Example 3: Default Method Inheritance
     */
    public void defaultMethodInheritance() {
        System.out.println("\n=== Default Method Inheritance ===");

        class Dog implements Pet {
            @Override
            public void makeSound() {
                System.out.println("Woof!");
            }

            @Override
            public void play() {
                System.out.println("Dog is playing fetch");
            }
        }

        Dog dog = new Dog();
        dog.makeSound();
        dog.eat();
        dog.sleep();
        dog.play();
        dog.beFriendly();
    }

    /**
     * Example 4: Default Method with Static Methods
     */
    public void defaultMethodWithStaticMethods() {
        System.out.println("\n=== Default Method with Static Methods ===");

        MathUtils calculator = (a, b) -> a * a + b * b; // Custom implementation

        System.out.println("Custom calculation: " + calculator.calculate(3, 4));
        System.out.println("Default add: " + calculator.add(5, 3));
        System.out.println("Default subtract: " + calculator.subtract(5, 3));
        System.out.println("Static multiply: " + MathUtils.multiply(5, 3));
        System.out.println("Static divide: " + MathUtils.divide(10, 2));
    }

    /**
     * Example 5: Default Method with Collection Interface
     */
    public void defaultMethodWithCollectionInterface() {
        System.out.println("\n=== Default Method with Collection Interface ===");

        // Custom collection implementation
        class SimpleList<T> implements Collection<T> {
            private List<T> items = new ArrayList<>();

            @Override
            public int size() {
                return items.size();
            }

            @Override
            public boolean isEmpty() {
                return items.isEmpty();
            }

            @Override
            public boolean contains(Object o) {
                return items.contains(o);
            }

            @Override
            public Iterator<T> iterator() {
                return items.iterator();
            }

            @Override
            public Object[] toArray() {
                return items.toArray();
            }

            @Override
            public <T1> T1[] toArray(T1[] a) {
                return items.toArray(a);
            }

            @Override
            public boolean add(T t) {
                return items.add(t);
            }

            @Override
            public boolean remove(Object o) {
                return items.remove(o);
            }

            @Override
            public boolean containsAll(Collection<?> c) {
                return items.containsAll(c);
            }

            @Override
            public boolean addAll(Collection<? extends T> c) {
                return items.addAll(c);
            }

            @Override
            public boolean removeAll(Collection<?> c) {
                return items.removeAll(c);
            }

            @Override
            public boolean retainAll(Collection<?> c) {
                return items.retainAll(c);
            }

            @Override
            public void clear() {
                items.clear();
            }
        }

        SimpleList<String> list = new SimpleList<>();
        list.add("Hello");
        list.add("World");
        list.add("Java");

        // Using default methods from Collection interface
        System.out.println("List size: " + list.size());
        System.out.println("Is empty: " + list.isEmpty());

        // Default method: forEach
        System.out.println("Items:");
        list.forEach(System.out::println);

        // Default method: removeIf
        list.removeIf(s -> s.startsWith("H"));
        System.out.println("After removing items starting with 'H': " + list);

        // Default method: stream
        long count = list.stream().count();
        System.out.println("Count after removal: " + count);
    }

    /**
     * Example 6: Default Method with Comparator
     */
    public void defaultMethodWithComparator() {
        System.out.println("\n=== Default Method with Comparator ===");

        List<String> names = Arrays.asList("Alice", "Bob", "Charlie", "Diana");

        // Using default methods from Comparator
        Comparator<String> byLength = Comparator.comparing(String::length);
        Comparator<String> byLengthThenAlphabetically = byLength.thenComparing(String::compareTo);

        names.sort(byLengthThenAlphabetically);
        System.out.println("Sorted by length then alphabetically: " + names);

        // Using reversed
        names.sort(byLength.reversed());
        System.out.println("Sorted by length (descending): " + names);

        // Using nullsFirst
        List<String> namesWithNull = Arrays.asList("Alice", null, "Bob", null, "Charlie");
        namesWithNull.sort(Comparator.nullsFirst(String::compareTo));
        System.out.println("Sorted with nulls first: " + namesWithNull);
    }

    /**
     * Example 7: Default Method with Function Interface
     */
    public void defaultMethodWithFunctionInterface() {
        System.out.println("\n=== Default Method with Function Interface ===");

        Function<String, String> toUpperCase = String::toUpperCase;
        Function<String, String> addPrefix = s -> "PREFIX: " + s;

        // Using default method: andThen
        Function<String, String> toUpperCaseThenAddPrefix = toUpperCase.andThen(addPrefix);
        System.out.println("Result: " + toUpperCaseThenAddPrefix.apply("hello"));

        // Using default method: compose
        Function<String, String> addPrefixThenToUpperCase = toUpperCase.compose(addPrefix);
        System.out.println("Result: " + addPrefixThenToUpperCase.apply("hello"));

        // Using default method: identity
        Function<String, String> identity = Function.identity();
        System.out.println("Identity: " + identity.apply("hello"));
    }

    /**
     * Example 8: Default Method with Predicate Interface
     */
    public void defaultMethodWithPredicateInterface() {
        System.out.println("\n=== Default Method with Predicate Interface ===");

        Predicate<String> isLong = s -> s.length() > 5;
        Predicate<String> startsWithA = s -> s.startsWith("A");

        // Using default method: and
        Predicate<String> isLongAndStartsWithA = isLong.and(startsWithA);

        // Using default method: or
        Predicate<String> isLongOrStartsWithA = isLong.or(startsWithA);

        // Using default method: negate
        Predicate<String> isNotLong = isLong.negate();

        List<String> words = Arrays.asList("Alice", "Bob", "Charlie", "Diana", "Eve");

        System.out.println("Long and starts with A: " + filter(words, isLongAndStartsWithA));
        System.out.println("Long or starts with A: " + filter(words, isLongOrStartsWithA));
        System.out.println("Not long: " + filter(words, isNotLong));
    }

    /**
     * Example 9: Default Method with Consumer Interface
     */
    public void defaultMethodWithConsumerInterface() {
        System.out.println("\n=== Default Method with Consumer Interface ===");

        Consumer<String> print = System.out::println;
        Consumer<String> addPrefix = s -> System.out.print("PREFIX: ");

        // Using default method: andThen
        Consumer<String> printWithPrefix = addPrefix.andThen(print);

        List<String> words = Arrays.asList("Hello", "World", "Java");

        System.out.println("Printing with prefix:");
        words.forEach(printWithPrefix);
    }

    /**
     * Example 10: Custom Interface with Default Methods
     */
    public void customInterfaceWithDefaultMethods() {
        System.out.println("\n=== Custom Interface with Default Methods ===");

        Logger consoleLogger = message -> System.out.println("Console: " + message);
        Logger fileLogger = message -> System.out.println("File: " + message);

        // Using default methods
        consoleLogger.logInfo("Application started");
        consoleLogger.logWarning("Memory usage is high");
        consoleLogger.logError("Connection failed");

        // Using andThen
        Logger combinedLogger = consoleLogger.andThen(fileLogger);
        combinedLogger.log("This message goes to both loggers");
    }

    // Helper method
    private <T> List<T> filter(List<T> list, Predicate<T> predicate) {
        List<T> result = new ArrayList<>();
        for (T item : list) {
            if (predicate.test(item)) {
                result.add(item);
            }
        }
        return result;
    }

    /**
     * Run all default method examples
     */
    public void runAllExamples() {
        basicDefaultMethod();
        defaultMethodWithMultipleImplementations();
        defaultMethodInheritance();
        defaultMethodWithStaticMethods();
        defaultMethodWithCollectionInterface();
        defaultMethodWithComparator();
        defaultMethodWithFunctionInterface();
        defaultMethodWithPredicateInterface();
        defaultMethodWithConsumerInterface();
        customInterfaceWithDefaultMethods();
    }

    // Interface definitions
    @FunctionalInterface
    interface Calculator {
        int calculate(int a, int b);

        default int add(int a, int b) {
            return a + b;
        }

        default int multiply(int a, int b) {
            return a * b;
        }
    }

    interface Vehicle {
        void start();

        default void stop() {
            System.out.println("Vehicle stopped");
        }

        default void honk() {
            System.out.println("Beep beep!");
        }
    }

    interface Animal {
        void makeSound();

        default void eat() {
            System.out.println("Animal is eating");
        }

        default void sleep() {
            System.out.println("Animal is sleeping");
        }
    }

    interface Pet extends Animal {
        void play();

        @Override
        default void eat() {
            System.out.println("Pet is eating pet food");
        }

        default void beFriendly() {
            System.out.println("Pet is being friendly");
        }
    }

    interface MathUtils {
        int calculate(int a, int b);

        default int add(int a, int b) {
            return a + b;
        }

        default int subtract(int a, int b) {
            return a - b;
        }

        static int multiply(int a, int b) {
            return a * b;
        }

        static int divide(int a, int b) {
            if (b == 0) {
                throw new IllegalArgumentException("Division by zero");
            }
            return a / b;
        }
    }

    interface Logger {
        void log(String message);

        default void logInfo(String message) {
            log("INFO: " + message);
        }

        default void logWarning(String message) {
            log("WARNING: " + message);
        }

        default void logError(String message) {
            log("ERROR: " + message);
        }

        default Logger andThen(Logger other) {
            return message -> {
                this.log(message);
                other.log(message);
            };
        }
    }
}
