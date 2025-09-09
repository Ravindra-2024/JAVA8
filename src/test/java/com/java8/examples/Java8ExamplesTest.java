package com.java8.examples;

import com.java8.examples.lambda.LambdaExpressions;
import com.java8.examples.functionalinterfaces.FunctionalInterfaces;
import com.java8.examples.stream.StreamAPI;
import com.java8.examples.optional.OptionalClass;
import com.java8.examples.methodreferences.MethodReferences;
import com.java8.examples.defaultmethods.DefaultMethods;
import com.java8.examples.datetime.DateTimeAPI;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.BeforeEach;
import static org.junit.jupiter.api.Assertions.*;

/**
 * Comprehensive test class for Java 8 examples
 * Tests all the core Java 8 features with practical examples
 */
public class Java8ExamplesTest {

    private LambdaExpressions lambdaExpressions;
    private FunctionalInterfaces functionalInterfaces;
    private StreamAPI streamAPI;
    private OptionalClass optionalClass;
    private MethodReferences methodReferences;
    private DefaultMethods defaultMethods;
    private DateTimeAPI dateTimeAPI;

    @BeforeEach
    void setUp() {
        lambdaExpressions = new LambdaExpressions();
        functionalInterfaces = new FunctionalInterfaces();
        streamAPI = new StreamAPI();
        optionalClass = new OptionalClass();
        methodReferences = new MethodReferences();
        defaultMethods = new DefaultMethods();
        dateTimeAPI = new DateTimeAPI();
    }

    @Test
    void testLambdaExpressions() {
        System.out.println("Testing Lambda Expressions...");
        assertDoesNotThrow(() -> lambdaExpressions.runAllExamples());
    }

    @Test
    void testFunctionalInterfaces() {
        System.out.println("Testing Functional Interfaces...");
        assertDoesNotThrow(() -> functionalInterfaces.runAllExamples());
    }

    @Test
    void testStreamAPI() {
        System.out.println("Testing Stream API...");
        assertDoesNotThrow(() -> streamAPI.runAllExamples());
    }

    @Test
    void testOptionalClass() {
        System.out.println("Testing Optional Class...");
        assertDoesNotThrow(() -> optionalClass.runAllExamples());
    }

    @Test
    void testMethodReferences() {
        System.out.println("Testing Method References...");
        assertDoesNotThrow(() -> methodReferences.runAllExamples());
    }

    @Test
    void testDefaultMethods() {
        System.out.println("Testing Default Methods...");
        assertDoesNotThrow(() -> defaultMethods.runAllExamples());
    }

    @Test
    void testDateTimeAPI() {
        System.out.println("Testing Date/Time API...");
        assertDoesNotThrow(() -> dateTimeAPI.runAllExamples());
    }

    @Test
    void testAllJava8Features() {
        System.out.println("Testing All Java 8 Features...");
        assertDoesNotThrow(() -> {
            lambdaExpressions.runAllExamples();
            functionalInterfaces.runAllExamples();
            streamAPI.runAllExamples();
            optionalClass.runAllExamples();
            methodReferences.runAllExamples();
            defaultMethods.runAllExamples();
            dateTimeAPI.runAllExamples();
        });
    }
}
