# Java 8 Core Concepts - Comprehensive Examples

This project demonstrates all the core concepts of Java 8 with practical, real-world examples. It's designed to help developers understand and master the powerful features introduced in Java 8.

## 🚀 Features Covered

### 1. **Lambda Expressions**
- Basic lambda syntax and usage
- Lambda with parameters and return types
- Lambda with collections and functional interfaces
- Exception handling in lambdas
- Custom functional interfaces

### 2. **Functional Interfaces**
- Built-in functional interfaces (Predicate, Function, Consumer, Supplier)
- Custom functional interfaces
- Method chaining and composition
- Primitive functional interfaces

### 3. **Stream API**
- Stream creation and operations
- Filtering, mapping, and reducing
- Collectors and grouping
- Parallel processing
- Primitive streams (IntStream, LongStream, DoubleStream)

### 4. **Optional Class**
- Creating and using Optional objects
- Safe value extraction
- Optional chaining and composition
- Best practices and common patterns

### 5. **Method References**
- Static method references
- Instance method references
- Constructor references
- Arbitrary object method references

### 6. **Default Methods**
- Interface default methods
- Multiple inheritance with default methods
- Static methods in interfaces
- Default method resolution

### 7. **Date/Time API**
- LocalDate, LocalTime, LocalDateTime
- ZonedDateTime and timezone handling
- Duration and Period
- DateTimeFormatter and parsing
- TemporalAdjusters and ChronoUnit

## 📁 Project Structure

```
src/
├── main/java/com/java8/examples/
│   ├── model/
│   │   └── Person.java                    # Model class for examples
│   ├── lambda/
│   │   └── LambdaExpressions.java        # Lambda expression examples
│   ├── functionalinterfaces/
│   │   └── FunctionalInterfaces.java     # Functional interface examples
│   ├── stream/
│   │   └── StreamAPI.java                # Stream API examples
│   ├── optional/
│   │   └── OptionalClass.java            # Optional class examples
│   ├── methodreferences/
│   │   └── MethodReferences.java         # Method reference examples
│   ├── defaultmethods/
│   │   └── DefaultMethods.java           # Default method examples
│   ├── datetime/
│   │   └── DateTimeAPI.java              # Date/Time API examples
│   └── Java8ExamplesRunner.java          # Main runner class
└── test/java/com/java8/examples/
    └── Java8ExamplesTest.java            # Comprehensive test suite
```

## 🛠️ Prerequisites

- Java 8 or higher
- Maven 3.6 or higher
- IDE (IntelliJ IDEA, Eclipse, or VS Code)

## 🚀 Getting Started

### 1. Clone the Repository
```bash
git clone <repository-url>
cd java8-core-concepts
```

### 2. Build the Project
```bash
mvn clean compile
```

### 3. Run the Examples
```bash
# Run all examples
mvn exec:java -Dexec.mainClass="com.java8.examples.Java8ExamplesRunner"

# Or run specific examples
mvn exec:java -Dexec.mainClass="com.java8.examples.lambda.LambdaExpressions"
mvn exec:java -Dexec.mainClass="com.java8.examples.stream.StreamAPI"
```

### 4. Run Tests
```bash
# Run all tests
mvn test

# Run specific test
mvn test -Dtest=Java8ExamplesTest
```

## 📚 Usage Examples

### Lambda Expressions
```java
// Basic lambda
Runnable r = () -> System.out.println("Hello Lambda!");

// Lambda with parameters
Function<String, Integer> length = s -> s.length();

// Lambda with collections
list.forEach(item -> System.out.println(item));
```

### Stream API
```java
// Filter and map
List<String> result = list.stream()
    .filter(s -> s.length() > 5)
    .map(String::toUpperCase)
    .collect(Collectors.toList());
```

### Optional
```java
// Safe value extraction
Optional<String> optional = Optional.of("Hello");
String value = optional.orElse("Default");
```

### Method References
```java
// Static method reference
Function<String, Integer> parseInt = Integer::parseInt;

// Instance method reference
Consumer<String> print = System.out::println;

// Constructor reference
Supplier<List<String>> listSupplier = ArrayList::new;
```

## 🧪 Testing

The project includes comprehensive tests for all features:

```bash
# Run all tests
mvn test

# Run with verbose output
mvn test -Dtest=Java8ExamplesTest -X

# Run specific test method
mvn test -Dtest=Java8ExamplesTest#testLambdaExpressions
```

## 📖 Learning Path

1. **Start with Lambda Expressions** - Foundation of functional programming in Java
2. **Learn Functional Interfaces** - Understand the building blocks
3. **Master Stream API** - Most powerful feature for data processing
4. **Explore Optional** - Safe null handling
5. **Practice Method References** - Cleaner code with method references
6. **Understand Default Methods** - Interface evolution
7. **Use Date/Time API** - Modern date and time handling

## 🔧 Customization

### Adding New Examples
1. Create a new class in the appropriate package
2. Implement examples with clear documentation
3. Add a `runAllExamples()` method
4. Update the main runner class
5. Add corresponding tests

### Extending Existing Examples
1. Add new methods to existing classes
2. Update the `runAllExamples()` method
3. Add tests for new functionality

## 📝 Best Practices

### Lambda Expressions
- Keep lambdas short and readable
- Use method references when possible
- Avoid complex logic in lambdas

### Stream API
- Use parallel streams for large datasets
- Prefer method references over lambdas
- Chain operations for better readability

### Optional
- Use Optional for return types, not parameters
- Avoid Optional in collections
- Use orElseGet() for expensive operations

### Method References
- Use when lambda just calls a method
- Prefer static method references
- Use constructor references for object creation

## 🤝 Contributing

1. Fork the repository
2. Create a feature branch
3. Add your examples
4. Write tests
5. Submit a pull request

## 📄 License

This project is licensed under the MIT License - see the LICENSE file for details.

## 🙏 Acknowledgments

- Oracle Java Documentation
- Java 8 in Action by Raoul-Gabriel Urma, Mario Fusco, and Alan Mycroft
- Community contributions and feedback

## 📞 Support

If you have questions or need help:

1. Check the examples in the code
2. Read the inline documentation
3. Run the tests to see expected behavior
4. Create an issue for bugs or feature requests

---

**Happy Learning Java 8! 🎉**

This project is designed to be a comprehensive learning resource. Each example is carefully crafted to demonstrate real-world usage patterns and best practices. Take your time to understand each concept, and don't hesitate to experiment with the code!
