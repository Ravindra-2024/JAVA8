package com.java8.examples.stream;

import com.java8.examples.model.Person;
import java.time.LocalDate;
import java.util.*;
import java.util.stream.*;

/**
 * Demonstrates Stream API - a powerful abstraction for processing sequences of
 * elements
 * Streams provide a functional approach to processing collections
 */
public class StreamAPI {

    private List<Person> people;
    private List<Integer> numbers;
    private List<String> words;

    public StreamAPI() {
        initializeData();
    }

    private void initializeData() {
        people = Arrays.asList(
                new Person("Alice", 25, "New York", LocalDate.of(1998, 5, 15), 50000),
                new Person("Bob", 30, "London", LocalDate.of(1993, 8, 22), 60000),
                new Person("Charlie", 22, "Paris", LocalDate.of(2001, 3, 10), 45000),
                new Person("Diana", 35, "Tokyo", LocalDate.of(1988, 12, 5), 70000),
                new Person("Eve", 28, "New York", LocalDate.of(1995, 7, 18), 55000),
                new Person("Frank", 40, "London", LocalDate.of(1983, 9, 30), 80000));

        numbers = Arrays.asList(1, 2, 3, 4, 5, 6, 7, 8, 9, 10, 11, 12, 13, 14, 15);
        words = Arrays.asList("hello", "world", "java", "stream", "lambda", "functional", "programming");
    }

    /**
     * Example 1: Basic Stream Operations
     */
    public void basicStreamOperations() {
        System.out.println("=== Basic Stream Operations ===");

        // Filter even numbers
        List<Integer> evenNumbers = numbers.stream()
                .filter(n -> n % 2 == 0)
                .collect(Collectors.toList());
        System.out.println("Even numbers: " + evenNumbers);

        // Map to squares
        List<Integer> squares = numbers.stream()
                .map(n -> n * n)
                .collect(Collectors.toList());
        System.out.println("Squares: " + squares);

        // Filter and map in one pipeline
        List<Integer> evenSquares = numbers.stream()
                .filter(n -> n % 2 == 0)
                .map(n -> n * n)
                .collect(Collectors.toList());
        System.out.println("Even squares: " + evenSquares);
    }

    /**
     * Example 2: Stream Filtering
     */
    public void streamFiltering() {
        System.out.println("\n=== Stream Filtering ===");

        // Filter people by age
        List<Person> youngPeople = people.stream()
                .filter(p -> p.getAge() < 30)
                .collect(Collectors.toList());
        System.out.println("Young people (< 30): " + youngPeople);

        // Filter people by city
        List<Person> newYorkers = people.stream()
                .filter(p -> "New York".equals(p.getCity()))
                .collect(Collectors.toList());
        System.out.println("New Yorkers: " + newYorkers);

        // Multiple filters
        List<Person> youngNewYorkers = people.stream()
                .filter(p -> p.getAge() < 30)
                .filter(p -> "New York".equals(p.getCity()))
                .collect(Collectors.toList());
        System.out.println("Young New Yorkers: " + youngNewYorkers);
    }

    /**
     * Example 3: Stream Mapping
     */
    public void streamMapping() {
        System.out.println("\n=== Stream Mapping ===");

        // Map to names
        List<String> names = people.stream()
                .map(Person::getName)
                .collect(Collectors.toList());
        System.out.println("Names: " + names);

        // Map to ages
        List<Integer> ages = people.stream()
                .map(Person::getAge)
                .collect(Collectors.toList());
        System.out.println("Ages: " + ages);

        // Map to uppercase names
        List<String> upperCaseNames = people.stream()
                .map(Person::getName)
                .map(String::toUpperCase)
                .collect(Collectors.toList());
        System.out.println("Uppercase names: " + upperCaseNames);
    }

    /**
     * Example 4: Stream Sorting
     */
    public void streamSorting() {
        System.out.println("\n=== Stream Sorting ===");

        // Sort by name
        List<Person> sortedByName = people.stream()
                .sorted(Comparator.comparing(Person::getName))
                .collect(Collectors.toList());
        System.out.println("Sorted by name: " + sortedByName);

        // Sort by age (descending)
        List<Person> sortedByAgeDesc = people.stream()
                .sorted(Comparator.comparing(Person::getAge).reversed())
                .collect(Collectors.toList());
        System.out.println("Sorted by age (desc): " + sortedByAgeDesc);

        // Sort by multiple criteria
        List<Person> sortedByCityThenAge = people.stream()
                .sorted(Comparator.comparing(Person::getCity)
                        .thenComparing(Person::getAge))
                .collect(Collectors.toList());
        System.out.println("Sorted by city then age: " + sortedByCityThenAge);
    }

    /**
     * Example 5: Stream Collectors
     */
    public void streamCollectors() {
        System.out.println("\n=== Stream Collectors ===");

        // Collect to List
        List<String> names = people.stream()
                .map(Person::getName)
                .collect(Collectors.toList());
        System.out.println("Names list: " + names);

        // Collect to Set
        Set<String> cities = people.stream()
                .map(Person::getCity)
                .collect(Collectors.toSet());
        System.out.println("Cities set: " + cities);

        // Collect to Map
        Map<String, Integer> nameToAge = people.stream()
                .collect(Collectors.toMap(Person::getName, Person::getAge));
        System.out.println("Name to age map: " + nameToAge);

        // Group by city
        Map<String, List<Person>> peopleByCity = people.stream()
                .collect(Collectors.groupingBy(Person::getCity));
        System.out.println("People by city: " + peopleByCity);

        // Group by age range
        Map<String, List<Person>> peopleByAgeRange = people.stream()
                .collect(Collectors
                        .groupingBy(p -> p.getAge() < 30 ? "Young" : p.getAge() < 50 ? "Middle-aged" : "Senior"));
        System.out.println("People by age range: " + peopleByAgeRange);
    }

    /**
     * Example 6: Stream Reduction
     */
    public void streamReduction() {
        System.out.println("\n=== Stream Reduction ===");

        // Sum of ages
        int totalAge = people.stream()
                .mapToInt(Person::getAge)
                .sum();
        System.out.println("Total age: " + totalAge);

        // Average age
        OptionalDouble averageAge = people.stream()
                .mapToInt(Person::getAge)
                .average();
        System.out.println("Average age: " + averageAge.orElse(0.0));

        // Maximum age
        OptionalInt maxAge = people.stream()
                .mapToInt(Person::getAge)
                .max();
        System.out.println("Max age: " + maxAge.orElse(0));

        // Count
        long count = people.stream()
                .filter(p -> p.getAge() > 25)
                .count();
        System.out.println("People over 25: " + count);

        // Reduce with custom operation
        Optional<String> longestName = people.stream()
                .map(Person::getName)
                .reduce((name1, name2) -> name1.length() > name2.length() ? name1 : name2);
        System.out.println("Longest name: " + longestName.orElse("None"));
    }

    /**
     * Example 7: Stream FlatMap
     */
    public void streamFlatMap() {
        System.out.println("\n=== Stream FlatMap ===");

        List<List<String>> listOfLists = Arrays.asList(
                Arrays.asList("a", "b", "c"),
                Arrays.asList("d", "e", "f"),
                Arrays.asList("g", "h", "i"));

        // Flatten the list of lists
        List<String> flattened = listOfLists.stream()
                .flatMap(List::stream)
                .collect(Collectors.toList());
        System.out.println("Flattened list: " + flattened);

        // FlatMap with words
        List<String> allWords = words.stream()
                .flatMap(word -> Arrays.stream(word.split("")))
                .collect(Collectors.toList());
        System.out.println("All characters: " + allWords);
    }

    /**
     * Example 8: Stream Peek and ForEach
     */
    public void streamPeekAndForEach() {
        System.out.println("\n=== Stream Peek and ForEach ===");

        // Peek for debugging
        List<String> processedNames = people.stream()
                .peek(p -> System.out.println("Processing: " + p.getName()))
                .map(Person::getName)
                .map(String::toUpperCase)
                .peek(name -> System.out.println("After processing: " + name))
                .collect(Collectors.toList());

        System.out.println("Final result: " + processedNames);

        // ForEach for side effects
        System.out.println("People in New York:");
        people.stream()
                .filter(p -> "New York".equals(p.getCity()))
                .forEach(p -> System.out.println("  - " + p.getName()));
    }

    /**
     * Example 9: Stream Parallel Processing
     */
    public void streamParallelProcessing() {
        System.out.println("\n=== Stream Parallel Processing ===");

        // Sequential processing
        long startTime = System.currentTimeMillis();
        List<Integer> sequentialSquares = numbers.stream()
                .map(n -> n * n)
                .collect(Collectors.toList());
        long sequentialTime = System.currentTimeMillis() - startTime;

        // Parallel processing
        startTime = System.currentTimeMillis();
        List<Integer> parallelSquares = numbers.parallelStream()
                .map(n -> n * n)
                .collect(Collectors.toList());
        long parallelTime = System.currentTimeMillis() - startTime;

        System.out.println("Sequential time: " + sequentialTime + "ms");
        System.out.println("Parallel time: " + parallelTime + "ms");
        System.out.println("Results equal: " + sequentialSquares.equals(parallelSquares));
    }

    /**
     * Example 10: Stream with Optional
     */
    public void streamWithOptional() {
        System.out.println("\n=== Stream with Optional ===");

        // Find first person with age > 30
        Optional<Person> firstOldPerson = people.stream()
                .filter(p -> p.getAge() > 30)
                .findFirst();

        if (firstOldPerson.isPresent()) {
            System.out.println("First person over 30: " + firstOldPerson.get().getName());
        } else {
            System.out.println("No person found over 30");
        }

        // Find any person from London
        Optional<Person> londonPerson = people.stream()
                .filter(p -> "London".equals(p.getCity()))
                .findAny();

        londonPerson.ifPresent(p -> System.out.println("London person: " + p.getName()));

        // Check if all people are adults
        boolean allAdults = people.stream()
                .allMatch(p -> p.getAge() >= 18);
        System.out.println("All adults: " + allAdults);

        // Check if any person is from Tokyo
        boolean anyTokyo = people.stream()
                .anyMatch(p -> "Tokyo".equals(p.getCity()));
        System.out.println("Any from Tokyo: " + anyTokyo);
    }

    /**
     * Example 11: Stream with Primitive Streams
     */
    public void streamWithPrimitiveStreams() {
        System.out.println("\n=== Stream with Primitive Streams ===");

        // IntStream operations
        int sum = people.stream()
                .mapToInt(Person::getAge)
                .sum();
        System.out.println("Sum of ages: " + sum);

        // DoubleStream operations
        double averageSalary = people.stream()
                .mapToDouble(Person::getSalary)
                .average()
                .orElse(0.0);
        System.out.println("Average salary: " + averageSalary);

        // LongStream operations
        long count = people.stream()
                .mapToLong(p -> p.getAge())
                .count();
        System.out.println("Total people: " + count);
    }

    /**
     * Example 12: Complex Stream Pipeline
     */
    public void complexStreamPipeline() {
        System.out.println("\n=== Complex Stream Pipeline ===");

        // Find the highest paid person in each city
        Map<String, Optional<Person>> highestPaidByCity = people.stream()
                .collect(Collectors.groupingBy(
                        Person::getCity,
                        Collectors.maxBy(Comparator.comparing(Person::getSalary))));

        System.out.println("Highest paid by city:");
        highestPaidByCity.forEach((city, person) -> person
                .ifPresent(p -> System.out.println("  " + city + ": " + p.getName() + " ($" + p.getSalary() + ")")));

        // Calculate statistics for each city
        Map<String, Double> averageSalaryByCity = people.stream()
                .collect(Collectors.groupingBy(
                        Person::getCity,
                        Collectors.averagingDouble(Person::getSalary)));

        System.out.println("Average salary by city:");
        averageSalaryByCity.forEach(
                (city, avgSalary) -> System.out.println("  " + city + ": $" + String.format("%.2f", avgSalary)));
    }

    /**
     * Run all stream examples
     */
    public void runAllExamples() {
        basicStreamOperations();
        streamFiltering();
        streamMapping();
        streamSorting();
        streamCollectors();
        streamReduction();
        streamFlatMap();
        streamPeekAndForEach();
        streamParallelProcessing();
        streamWithOptional();
        streamWithPrimitiveStreams();
        complexStreamPipeline();
    }
}
