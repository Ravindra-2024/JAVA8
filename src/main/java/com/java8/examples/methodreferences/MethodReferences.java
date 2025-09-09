package com.java8.examples.methodreferences;

import com.java8.examples.model.Person;
import java.time.LocalDate;
import java.util.*;
import java.util.function.*;

/**
 * Demonstrates Method References - a shorthand notation for lambda expressions
 * Method references make code more readable and concise
 */
public class MethodReferences {

    private List<Person> people;
    private List<String> words;
    private List<Integer> numbers;

    public MethodReferences() {
        initializeData();
    }

    private void initializeData() {
        people = Arrays.asList(
                new Person("Alice", 25, "New York", LocalDate.of(1998, 5, 15), 50000),
                new Person("Bob", 30, "London", LocalDate.of(1993, 8, 22), 60000),
                new Person("Charlie", 22, "Paris", LocalDate.of(2001, 3, 10), 45000),
                new Person("Diana", 35, "Tokyo", LocalDate.of(1988, 12, 5), 70000));

        words = Arrays.asList("hello", "world", "java", "lambda", "method", "reference");
        numbers = Arrays.asList(1, 2, 3, 4, 5, 6, 7, 8, 9, 10);
    }

    /**
     * Example 1: Reference to Static Method
     */
    public void staticMethodReference() {
        System.out.println("=== Reference to Static Method ===");

        // Lambda expression
        Function<String, Integer> parseIntLambda = s -> Integer.parseInt(s);

        // Method reference
        Function<String, Integer> parseIntMethodRef = Integer::parseInt;

        System.out.println("Lambda: " + parseIntLambda.apply("123"));
        System.out.println("Method ref: " + parseIntMethodRef.apply("456"));

        // Another example with Collections.sort
        List<String> names = new ArrayList<>(Arrays.asList("Charlie", "Alice", "Bob"));

        // Lambda expression
        names.sort((s1, s2) -> s1.compareTo(s2));
        System.out.println("Sorted with lambda: " + names);

        // Method reference
        names.sort(String::compareTo);
        System.out.println("Sorted with method ref: " + names);
    }

    /**
     * Example 2: Reference to Instance Method of Particular Object
     */
    public void instanceMethodReference() {
        System.out.println("\n=== Reference to Instance Method of Particular Object ===");

        StringBuilder sb = new StringBuilder();

        // Lambda expression
        Consumer<String> appendLambda = s -> sb.append(s);

        // Method reference
        Consumer<String> appendMethodRef = sb::append;

        words.forEach(appendMethodRef);
        System.out.println("StringBuilder content: " + sb.toString());

        // Another example with System.out.println
        // Lambda expression
        Consumer<String> printLambda = s -> System.out.println(s);

        // Method reference
        Consumer<String> printMethodRef = System.out::println;

        System.out.println("Printing with method reference:");
        words.forEach(printMethodRef);
    }

    /**
     * Example 3: Reference to Instance Method of Arbitrary Object
     */
    public void arbitraryInstanceMethodReference() {
        System.out.println("\n=== Reference to Instance Method of Arbitrary Object ===");

        // Lambda expression
        Function<String, String> toUpperCaseLambda = s -> s.toUpperCase();

        // Method reference
        Function<String, String> toUpperCaseMethodRef = String::toUpperCase;

        List<String> upperCaseWords = words.stream()
                .map(toUpperCaseMethodRef)
                .collect(java.util.stream.Collectors.toList());
        System.out.println("Uppercase words: " + upperCaseWords);

        // Another example with length
        Function<String, Integer> lengthLambda = s -> s.length();
        Function<String, Integer> lengthMethodRef = String::length;

        List<Integer> lengths = words.stream()
                .map(lengthMethodRef)
                .collect(java.util.stream.Collectors.toList());
        System.out.println("Word lengths: " + lengths);
    }

    /**
     * Example 4: Reference to Constructor
     */
    public void constructorReference() {
        System.out.println("\n=== Reference to Constructor ===");

        // Lambda expression
        Supplier<List<String>> listSupplierLambda = () -> new ArrayList<>();

        // Method reference
        Supplier<List<String>> listSupplierMethodRef = ArrayList::new;

        List<String> newList = listSupplierMethodRef.get();
        newList.add("Item 1");
        newList.add("Item 2");
        System.out.println("New list: " + newList);

        // Constructor with parameters
        Function<String, Person> personConstructorLambda = name -> new Person(name, 0, "", null, 0);
        // Note: Person::new won't work here because Person doesn't have a
        // single-parameter constructor
        // We'll use the lambda instead
        Function<String, Person> personConstructorMethodRef = name -> new Person(name, 0, "", null, 0);

        Person newPerson = personConstructorMethodRef.apply("John");
        System.out.println("New person: " + newPerson.getName());
    }

    /**
     * Example 5: Method Reference with Collections
     */
    public void methodReferenceWithCollections() {
        System.out.println("\n=== Method Reference with Collections ===");

        // Sorting with method reference
        List<Person> sortedByAge = new ArrayList<>(people);
        sortedByAge.sort(Comparator.comparing(Person::getAge));
        System.out.println("Sorted by age: " + sortedByAge);

        // Filtering with method reference
        List<Person> adults = people.stream()
                .filter(p -> p.getAge() >= 18)
                .collect(java.util.stream.Collectors.toList());
        System.out.println("Adults: " + adults);

        // Mapping with method reference
        List<String> names = people.stream()
                .map(Person::getName)
                .collect(java.util.stream.Collectors.toList());
        System.out.println("Names: " + names);
    }

    /**
     * Example 6: Method Reference with Stream API
     */
    public void methodReferenceWithStream() {
        System.out.println("\n=== Method Reference with Stream API ===");

        // Filter, map, and collect
        List<String> longNames = people.stream()
                .map(Person::getName)
                .filter(name -> name.length() > 4)
                .map(String::toUpperCase)
                .collect(java.util.stream.Collectors.toList());
        System.out.println("Long names in uppercase: " + longNames);

        // Grouping by method reference
        Map<String, List<Person>> peopleByCity = people.stream()
                .collect(java.util.stream.Collectors.groupingBy(Person::getCity));
        System.out.println("People by city: " + peopleByCity);

        // Reducing with method reference
        Optional<String> longestName = people.stream()
                .map(Person::getName)
                .reduce((name1, name2) -> name1.length() > name2.length() ? name1 : name2);
        System.out.println("Longest name: " + longestName.orElse("None"));
    }

    /**
     * Example 7: Method Reference with Predicate
     */
    public void methodReferenceWithPredicate() {
        System.out.println("\n=== Method Reference with Predicate ===");

        // Using String methods as predicates
        List<String> nonEmptyWords = words.stream()
                .filter(String::isEmpty)
                .collect(java.util.stream.Collectors.toList());
        System.out.println("Empty words: " + nonEmptyWords);

        // Using custom method as predicate
        List<Person> youngPeople = people.stream()
                .filter(this::isYoung)
                .collect(java.util.stream.Collectors.toList());
        System.out.println("Young people: " + youngPeople);

        // Using Objects methods
        List<String> nonNullWords = Arrays.asList("hello", null, "world", null, "java")
                .stream()
                .filter(Objects::nonNull)
                .collect(java.util.stream.Collectors.toList());
        System.out.println("Non-null words: " + nonNullWords);
    }

    /**
     * Example 8: Method Reference with Function
     */
    public void methodReferenceWithFunction() {
        System.out.println("\n=== Method Reference with Function ===");

        // Using String methods as functions
        List<String> upperCaseWords = words.stream()
                .map(String::toUpperCase)
                .collect(java.util.stream.Collectors.toList());
        System.out.println("Uppercase words: " + upperCaseWords);

        // Using Integer methods
        List<String> numberStrings = numbers.stream()
                .map(String::valueOf)
                .collect(java.util.stream.Collectors.toList());
        System.out.println("Number strings: " + numberStrings);

        // Using custom method as function
        List<String> personDescriptions = people.stream()
                .map(this::getPersonDescription)
                .collect(java.util.stream.Collectors.toList());
        System.out.println("Person descriptions: " + personDescriptions);
    }

    /**
     * Example 9: Method Reference with Consumer
     */
    public void methodReferenceWithConsumer() {
        System.out.println("\n=== Method Reference with Consumer ===");

        // Using System.out.println
        System.out.println("Printing words:");
        words.forEach(System.out::println);

        // Using custom method as consumer
        System.out.println("Processing people:");
        people.forEach(this::processPerson);

        // Using method reference with Optional
        Optional<String> optional = Optional.of("Hello World");
        optional.ifPresent(System.out::println);
    }

    /**
     * Example 10: Method Reference with Supplier
     */
    public void methodReferenceWithSupplier() {
        System.out.println("\n=== Method Reference with Supplier ===");

        // Using constructor as supplier
        Supplier<List<String>> listSupplier = ArrayList::new;
        List<String> newList = listSupplier.get();
        newList.add("Item");
        System.out.println("New list: " + newList);

        // Using static method as supplier
        Supplier<Double> randomSupplier = Math::random;
        System.out.println("Random number: " + randomSupplier.get());

        // Using custom method as supplier
        Supplier<String> greetingSupplier = this::getGreeting;
        System.out.println("Greeting: " + greetingSupplier.get());
    }

    /**
     * Example 11: Method Reference with BinaryOperator
     */
    public void methodReferenceWithBinaryOperator() {
        System.out.println("\n=== Method Reference with BinaryOperator ===");

        // Using Integer methods
        BinaryOperator<Integer> maxOperator = Integer::max;
        BinaryOperator<Integer> minOperator = Integer::min;

        int max = numbers.stream().reduce(maxOperator).orElse(0);
        int min = numbers.stream().reduce(minOperator).orElse(0);

        System.out.println("Max number: " + max);
        System.out.println("Min number: " + min);

        // Using String methods
        BinaryOperator<String> concatOperator = String::concat;
        String concatenated = words.stream().reduce(concatOperator).orElse("");
        System.out.println("Concatenated words: " + concatenated);
    }

    /**
     * Example 12: Method Reference with UnaryOperator
     */
    public void methodReferenceWithUnaryOperator() {
        System.out.println("\n=== Method Reference with UnaryOperator ===");

        // Using String methods
        UnaryOperator<String> upperCaseOperator = String::toUpperCase;
        UnaryOperator<String> lowerCaseOperator = String::toLowerCase;

        List<String> upperCaseWords = words.stream()
                .map(upperCaseOperator)
                .collect(java.util.stream.Collectors.toList());
        System.out.println("Uppercase words: " + upperCaseWords);

        List<String> lowerCaseWords = words.stream()
                .map(lowerCaseOperator)
                .collect(java.util.stream.Collectors.toList());
        System.out.println("Lowercase words: " + lowerCaseWords);
    }

    // Helper methods for method references
    private boolean isYoung(Person person) {
        return person.getAge() < 30;
    }

    private String getPersonDescription(Person person) {
        return person.getName() + " (" + person.getAge() + " years old)";
    }

    private void processPerson(Person person) {
        System.out.println("Processing: " + person.getName());
    }

    private String getGreeting() {
        return "Hello from method reference!";
    }

    /**
     * Run all method reference examples
     */
    public void runAllExamples() {
        staticMethodReference();
        instanceMethodReference();
        arbitraryInstanceMethodReference();
        constructorReference();
        methodReferenceWithCollections();
        methodReferenceWithStream();
        methodReferenceWithPredicate();
        methodReferenceWithFunction();
        methodReferenceWithConsumer();
        methodReferenceWithSupplier();
        methodReferenceWithBinaryOperator();
        methodReferenceWithUnaryOperator();
    }
}
