package com.java8.examples.optional;

import com.java8.examples.model.Person;
import java.time.LocalDate;
import java.util.*;
import java.util.function.*;

/**
 * Demonstrates Optional class - a container object that may or may not contain
 * a non-null value
 * Optional helps avoid NullPointerException and makes code more readable
 */
public class OptionalClass {

    private List<Person> people;

    public OptionalClass() {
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
    }

    /**
     * Example 1: Creating Optional objects
     */
    public void creatingOptional() {
        System.out.println("=== Creating Optional Objects ===");

        // Empty Optional
        Optional<String> emptyOptional = Optional.empty();
        System.out.println("Empty optional: " + emptyOptional);

        // Optional with value
        Optional<String> optionalWithValue = Optional.of("Hello World");
        System.out.println("Optional with value: " + optionalWithValue);

        // Optional that may be null
        String nullableString = null;
        Optional<String> optionalOfNullable = Optional.ofNullable(nullableString);
        System.out.println("Optional of nullable: " + optionalOfNullable);

        // Optional with non-null value
        String nonNullString = "Java 8";
        Optional<String> optionalOfNonNull = Optional.ofNullable(nonNullString);
        System.out.println("Optional of non-null: " + optionalOfNonNull);
    }

    /**
     * Example 2: Checking if Optional has value
     */
    public void checkingOptionalValue() {
        System.out.println("\n=== Checking Optional Value ===");

        Optional<String> presentOptional = Optional.of("Present");
        Optional<String> emptyOptional = Optional.empty();

        // isPresent()
        System.out.println("Present optional is present: " + presentOptional.isPresent());
        System.out.println("Empty optional is present: " + emptyOptional.isPresent());

        // isEmpty() (Java 11+)
        System.out.println("Present optional is empty: " + presentOptional.isEmpty());
        System.out.println("Empty optional is empty: " + emptyOptional.isEmpty());
    }

    /**
     * Example 3: Getting value from Optional
     */
    public void gettingValueFromOptional() {
        System.out.println("\n=== Getting Value from Optional ===");

        Optional<String> presentOptional = Optional.of("Hello");
        Optional<String> emptyOptional = Optional.empty();

        // get() - throws NoSuchElementException if empty
        try {
            System.out.println("Present value: " + presentOptional.get());
            System.out.println("Empty value: " + emptyOptional.get());
        } catch (NoSuchElementException e) {
            System.out.println("Exception when getting empty value: " + e.getMessage());
        }

        // orElse() - returns default value if empty
        String presentValue = presentOptional.orElse("Default");
        String emptyValue = emptyOptional.orElse("Default");
        System.out.println("Present orElse: " + presentValue);
        System.out.println("Empty orElse: " + emptyValue);

        // orElseGet() - uses supplier if empty
        String presentValueGet = presentOptional.orElseGet(() -> "Default from supplier");
        String emptyValueGet = emptyOptional.orElseGet(() -> "Default from supplier");
        System.out.println("Present orElseGet: " + presentValueGet);
        System.out.println("Empty orElseGet: " + emptyValueGet);

        // orElseThrow() - throws exception if empty
        try {
            String presentValueThrow = presentOptional.orElseThrow(() -> new RuntimeException("No value"));
            System.out.println("Present orElseThrow: " + presentValueThrow);
            String emptyValueThrow = emptyOptional.orElseThrow(() -> new RuntimeException("No value"));
        } catch (RuntimeException e) {
            System.out.println("Exception from orElseThrow: " + e.getMessage());
        }
    }

    /**
     * Example 4: Optional with map and flatMap
     */
    public void optionalMapAndFlatMap() {
        System.out.println("\n=== Optional with map and flatMap ===");

        Optional<String> optional = Optional.of("hello world");

        // map() - transforms value if present
        Optional<String> upperCase = optional.map(String::toUpperCase);
        System.out.println("Uppercase: " + upperCase.orElse("Empty"));

        Optional<Integer> length = optional.map(String::length);
        System.out.println("Length: " + length.orElse(0));

        // flatMap() - flattens nested Optional
        Optional<String> flatMapped = optional.flatMap(s -> Optional.of(s.toUpperCase()));
        System.out.println("FlatMapped: " + flatMapped.orElse("Empty"));

        // Chaining map operations
        Optional<String> chained = optional
                .map(String::toUpperCase)
                .map(s -> s.replace(" ", "_"));
        System.out.println("Chained: " + chained.orElse("Empty"));
    }

    /**
     * Example 5: Optional with filter
     */
    public void optionalFilter() {
        System.out.println("\n=== Optional with filter ===");

        Optional<String> optional = Optional.of("hello");

        // Filter with condition
        Optional<String> filtered = optional.filter(s -> s.length() > 3);
        System.out.println("Filtered (length > 3): " + filtered.orElse("Empty"));

        Optional<String> filteredEmpty = optional.filter(s -> s.length() > 10);
        System.out.println("Filtered (length > 10): " + filteredEmpty.orElse("Empty"));

        // Filter with method reference
        Optional<String> filteredMethodRef = optional.filter(s -> s.startsWith("h"));
        System.out.println("Filtered (starts with 'h'): " + filteredMethodRef.orElse("Empty"));
    }

    /**
     * Example 6: Optional with ifPresent and ifPresentOrElse
     */
    public void optionalIfPresent() {
        System.out.println("\n=== Optional with ifPresent ===");

        Optional<String> presentOptional = Optional.of("Hello");
        Optional<String> emptyOptional = Optional.empty();

        // ifPresent() - executes action if value is present
        presentOptional.ifPresent(value -> System.out.println("Present value: " + value));
        emptyOptional.ifPresent(value -> System.out.println("This won't print"));

        // ifPresentOrElse() - executes action if present, else action if empty
        presentOptional.ifPresentOrElse(
                value -> System.out.println("Present: " + value),
                () -> System.out.println("No value present"));

        emptyOptional.ifPresentOrElse(
                value -> System.out.println("Present: " + value),
                () -> System.out.println("No value present"));
    }

    /**
     * Example 7: Optional with Stream
     */
    public void optionalWithStream() {
        System.out.println("\n=== Optional with Stream ===");

        Optional<String> optional = Optional.of("hello world");

        // Convert Optional to Stream
        List<String> words = optional
                .map(s -> s.split(" "))
                .map(Arrays::asList)
                .orElse(Collections.emptyList())
                .stream()
                .collect(java.util.stream.Collectors.toList());

        System.out.println("Words from optional: " + words);

        // Stream of Optional values
        List<Optional<String>> optionals = Arrays.asList(
                Optional.of("hello"),
                Optional.empty(),
                Optional.of("world"));

        List<String> values = optionals.stream()
                .filter(Optional::isPresent)
                .map(Optional::get)
                .collect(java.util.stream.Collectors.toList());

        System.out.println("Values from optionals: " + values);
    }

    /**
     * Example 8: Practical Optional usage with Person
     */
    public void practicalOptionalUsage() {
        System.out.println("\n=== Practical Optional Usage ===");

        // Find person by name
        Optional<Person> person = findPersonByName("Alice");
        person.ifPresent(p -> System.out.println("Found person: " + p.getName()));

        // Get person's city or default
        String city = findPersonByName("Bob")
                .map(Person::getCity)
                .orElse("Unknown");
        System.out.println("Bob's city: " + city);

        // Get person's salary or throw exception
        try {
            double salary = findPersonByName("Charlie")
                    .map(Person::getSalary)
                    .orElseThrow(() -> new RuntimeException("Person not found"));
            System.out.println("Charlie's salary: " + salary);
        } catch (RuntimeException e) {
            System.out.println("Exception: " + e.getMessage());
        }

        // Chain multiple operations
        String result = findPersonByName("Diana")
                .filter(p -> p.getAge() > 30)
                .map(Person::getName)
                .map(String::toUpperCase)
                .orElse("NOT FOUND");
        System.out.println("Diana (if over 30): " + result);
    }

    /**
     * Example 9: Optional with custom methods
     */
    public void optionalWithCustomMethods() {
        System.out.println("\n=== Optional with Custom Methods ===");

        // Safe division
        Optional<Double> result1 = safeDivide(10.0, 2.0);
        Optional<Double> result2 = safeDivide(10.0, 0.0);

        System.out.println("10 / 2 = " + result1.orElse(0.0));
        System.out.println("10 / 0 = " + result2.orElse(0.0));

        // Safe parsing
        Optional<Integer> parsed1 = safeParseInt("123");
        Optional<Integer> parsed2 = safeParseInt("abc");

        System.out.println("Parse '123': " + parsed1.orElse(0));
        System.out.println("Parse 'abc': " + parsed2.orElse(0));
    }

    /**
     * Example 10: Optional best practices
     */
    public void optionalBestPractices() {
        System.out.println("\n=== Optional Best Practices ===");

        // Good: Use Optional for return types
        Optional<Person> person = findPersonByName("Eve");

        // Good: Chain operations
        String result = person
                .map(Person::getCity)
                .filter(city -> city.length() > 5)
                .map(String::toUpperCase)
                .orElse("DEFAULT");
        System.out.println("Result: " + result);

        // Good: Use orElseGet for expensive operations
        String expensiveResult = person
                .map(Person::getName)
                .orElseGet(() -> expensiveDefaultValue());
        System.out.println("Expensive result: " + expensiveResult);

        // Good: Use orElseThrow for required values
        try {
            String requiredValue = person
                    .map(Person::getName)
                    .orElseThrow(() -> new IllegalArgumentException("Person name is required"));
            System.out.println("Required value: " + requiredValue);
        } catch (IllegalArgumentException e) {
            System.out.println("Exception: " + e.getMessage());
        }
    }

    // Helper methods
    private Optional<Person> findPersonByName(String name) {
        return people.stream()
                .filter(p -> name.equals(p.getName()))
                .findFirst();
    }

    private Optional<Double> safeDivide(double dividend, double divisor) {
        return divisor != 0 ? Optional.of(dividend / divisor) : Optional.empty();
    }

    private Optional<Integer> safeParseInt(String str) {
        try {
            return Optional.of(Integer.parseInt(str));
        } catch (NumberFormatException e) {
            return Optional.empty();
        }
    }

    private String expensiveDefaultValue() {
        System.out.println("Computing expensive default value...");
        return "EXPENSIVE_DEFAULT";
    }

    /**
     * Run all Optional examples
     */
    public void runAllExamples() {
        creatingOptional();
        checkingOptionalValue();
        gettingValueFromOptional();
        optionalMapAndFlatMap();
        optionalFilter();
        optionalIfPresent();
        optionalWithStream();
        practicalOptionalUsage();
        optionalWithCustomMethods();
        optionalBestPractices();
    }
}
