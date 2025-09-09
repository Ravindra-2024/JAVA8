package com.java8.examples.functionalinterfaces;

import java.util.*;
import java.util.function.*;

/**
 * Demonstrates Functional Interfaces - interfaces with exactly one abstract
 * method
 * Java 8 provides many built-in functional interfaces in java.util.function
 * package
 */
public class FunctionalInterfaces {

    /**
     * Example 1: Predicate<T> - takes one argument and returns boolean
     */
    public void predicateExample() {
        System.out.println("=== Predicate Example ===");

        List<Integer> numbers = Arrays.asList(1, 2, 3, 4, 5, 6, 7, 8, 9, 10);

        // Predicate for even numbers
        Predicate<Integer> isEven = n -> n % 2 == 0;

        // Predicate for numbers greater than 5
        Predicate<Integer> isGreaterThan5 = n -> n > 5;

        // Combining predicates
        Predicate<Integer> isEvenAndGreaterThan5 = isEven.and(isGreaterThan5);

        System.out.println("Even numbers: " + filter(numbers, isEven));
        System.out.println("Numbers > 5: " + filter(numbers, isGreaterThan5));
        System.out.println("Even and > 5: " + filter(numbers, isEvenAndGreaterThan5));
    }

    /**
     * Example 2: Function<T, R> - takes one argument and returns a result
     */
    public void functionExample() {
        System.out.println("\n=== Function Example ===");

        List<String> words = Arrays.asList("hello", "world", "java", "lambda");

        // Function to convert to uppercase
        Function<String, String> toUpperCase = s -> s.toUpperCase();

        // Function to get length
        Function<String, Integer> getLength = s -> s.length();

        // Function composition
        Function<String, Integer> getLengthOfUpperCase = toUpperCase.andThen(getLength);

        System.out.println("Uppercase: " + map(words, toUpperCase));
        System.out.println("Lengths: " + map(words, getLength));
        System.out.println("Length of uppercase: " + map(words, getLengthOfUpperCase));
    }

    /**
     * Example 3: Consumer<T> - takes one argument and returns void
     */
    public void consumerExample() {
        System.out.println("\n=== Consumer Example ===");

        List<String> names = Arrays.asList("Alice", "Bob", "Charlie");

        // Consumer to print names
        Consumer<String> printName = name -> System.out.println("Hello, " + name + "!");

        // Consumer to print with prefix
        Consumer<String> printWithPrefix = name -> System.out.print("Name: ");
        Consumer<String> printNameWithPrefix = printWithPrefix.andThen(printName);

        System.out.println("Simple consumer:");
        names.forEach(printName);

        System.out.println("Chained consumer:");
        names.forEach(printNameWithPrefix);
    }

    /**
     * Example 4: Supplier<T> - takes no arguments and returns a result
     */
    public void supplierExample() {
        System.out.println("\n=== Supplier Example ===");

        // Supplier for current timestamp
        Supplier<Long> currentTime = () -> System.currentTimeMillis();

        // Supplier for random number
        Supplier<Double> randomNumber = () -> Math.random();

        // Supplier for new ArrayList
        Supplier<List<String>> newList = () -> new ArrayList<>();

        System.out.println("Current time: " + currentTime.get());
        System.out.println("Random number: " + randomNumber.get());

        List<String> list = newList.get();
        list.add("Item 1");
        list.add("Item 2");
        System.out.println("New list: " + list);
    }

    /**
     * Example 5: UnaryOperator<T> - extends Function<T, T>
     */
    public void unaryOperatorExample() {
        System.out.println("\n=== UnaryOperator Example ===");

        List<Integer> numbers = Arrays.asList(1, 2, 3, 4, 5);

        // UnaryOperator to square a number
        UnaryOperator<Integer> square = n -> n * n;

        // UnaryOperator to double a number
        UnaryOperator<Integer> doubleValue = n -> n * 2;

        System.out.println("Original: " + numbers);
        System.out.println("Squared: " + map(numbers, square));
        System.out.println("Doubled: " + map(numbers, doubleValue));
    }

    /**
     * Example 6: BinaryOperator<T> - takes two arguments of same type and returns
     * result
     */
    public void binaryOperatorExample() {
        System.out.println("\n=== BinaryOperator Example ===");

        List<Integer> numbers1 = Arrays.asList(1, 2, 3);
        List<Integer> numbers2 = Arrays.asList(4, 5, 6);

        // BinaryOperator for addition
        BinaryOperator<Integer> add = (a, b) -> a + b;

        // BinaryOperator for multiplication
        BinaryOperator<Integer> multiply = (a, b) -> a * b;

        // BinaryOperator for maximum
        BinaryOperator<Integer> max = Integer::max;

        System.out.println("Addition: " + zip(numbers1, numbers2, add));
        System.out.println("Multiplication: " + zip(numbers1, numbers2, multiply));
        System.out.println("Maximum: " + zip(numbers1, numbers2, max));
    }

    /**
     * Example 7: BiFunction<T, U, R> - takes two arguments and returns a result
     */
    public void biFunctionExample() {
        System.out.println("\n=== BiFunction Example ===");

        List<String> names = Arrays.asList("Alice", "Bob", "Charlie");
        List<Integer> ages = Arrays.asList(25, 30, 35);

        // BiFunction to create person description
        BiFunction<String, Integer, String> createDescription = (name, age) -> name + " is " + age + " years old";

        List<String> descriptions = new ArrayList<>();
        for (int i = 0; i < names.size(); i++) {
            descriptions.add(createDescription.apply(names.get(i), ages.get(i)));
        }

        System.out.println("Descriptions: " + descriptions);
    }

    /**
     * Example 8: Custom Functional Interface
     */
    public void customFunctionalInterfaceExample() {
        System.out.println("\n=== Custom Functional Interface Example ===");

        // Using the custom functional interface
        TriFunction<Integer, Integer, Integer, Integer> addThree = (a, b, c) -> a + b + c;
        TriFunction<String, String, String, String> concatenate = (a, b, c) -> a + b + c;

        System.out.println("Add three numbers: " + addThree.apply(1, 2, 3));
        System.out.println("Concatenate strings: " + concatenate.apply("Hello", " ", "World"));
    }

    /**
     * Example 9: Method References with Functional Interfaces
     */
    public void methodReferenceExample() {
        System.out.println("\n=== Method Reference Example ===");

        List<String> names = Arrays.asList("Alice", "Bob", "Charlie");

        // Method reference to static method
        Function<String, Integer> parseInt = Integer::parseInt;

        // Method reference to instance method
        Function<String, String> toUpperCase = String::toUpperCase;

        // Method reference to constructor
        Supplier<List<String>> newList = ArrayList::new;

        System.out.println("Parse int: " + parseInt.apply("123"));
        System.out.println("To uppercase: " + toUpperCase.apply("hello"));

        List<String> list = newList.get();
        list.add("Item");
        System.out.println("New list: " + list);
    }

    /**
     * Example 10: Functional Interface with Default Methods
     */
    public void functionalInterfaceWithDefaultMethodsExample() {
        System.out.println("\n=== Functional Interface with Default Methods ===");

        Calculator add = (a, b) -> a + b;
        Calculator multiply = (a, b) -> a * b;

        Calculator addThenMultiply = add.andThen(multiply);

        System.out.println("Add: " + add.calculate(5, 3));
        System.out.println("Multiply: " + multiply.calculate(5, 3));
        System.out.println("Add then multiply: " + addThenMultiply.calculate(5, 3));
    }

    // Custom functional interfaces
    @FunctionalInterface
    interface TriFunction<T, U, V, R> {
        R apply(T t, U u, V v);
    }

    @FunctionalInterface
    interface Calculator {
        int calculate(int a, int b);

        default Calculator andThen(Calculator other) {
            return (a, b) -> other.calculate(calculate(a, b), 0);
        }

        default Calculator compose(Calculator other) {
            return (a, b) -> calculate(other.calculate(a, b), 0);
        }
    }

    // Helper methods
    private <T> List<T> filter(List<T> list, Predicate<T> predicate) {
        List<T> result = new ArrayList<>();
        for (T item : list) {
            if (predicate.test(item)) {
                result.add(item);
            }
        }
        return result;
    }

    private <T, R> List<R> map(List<T> list, Function<T, R> function) {
        List<R> result = new ArrayList<>();
        for (T item : list) {
            result.add(function.apply(item));
        }
        return result;
    }

    private <T> List<T> zip(List<T> list1, List<T> list2, BinaryOperator<T> operator) {
        List<T> result = new ArrayList<>();
        int minSize = Math.min(list1.size(), list2.size());
        for (int i = 0; i < minSize; i++) {
            result.add(operator.apply(list1.get(i), list2.get(i)));
        }
        return result;
    }

    /**
     * Run all functional interface examples
     */
    public void runAllExamples() {
        predicateExample();
        functionExample();
        consumerExample();
        supplierExample();
        unaryOperatorExample();
        binaryOperatorExample();
        biFunctionExample();
        customFunctionalInterfaceExample();
        methodReferenceExample();
        functionalInterfaceWithDefaultMethodsExample();
    }
}
