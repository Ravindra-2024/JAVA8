package com.java8.examples;

import com.java8.examples.lambda.LambdaExpressions;
import com.java8.examples.functionalinterfaces.FunctionalInterfaces;
import com.java8.examples.stream.StreamAPI;
import com.java8.examples.optional.OptionalClass;
import com.java8.examples.methodreferences.MethodReferences;
import com.java8.examples.defaultmethods.DefaultMethods;
import com.java8.examples.datetime.DateTimeAPI;

/**
 * Main runner class to demonstrate all Java 8 core concepts
 * This class provides a comprehensive overview of Java 8 features
 */
public class Java8ExamplesRunner {

    public static void main(String[] args) {
        System.out.println("===============================================");
        System.out.println("    Java 8 Core Concepts - Comprehensive Examples");
        System.out.println("===============================================");
        System.out.println();

        // Run all examples
        runLambdaExpressions();
        runFunctionalInterfaces();
        runStreamAPI();
        runOptionalClass();
        runMethodReferences();
        runDefaultMethods();
        runDateTimeAPI();

        System.out.println();
        System.out.println("===============================================");
        System.out.println("    All Java 8 examples completed successfully!");
        System.out.println("===============================================");
    }

    private static void runLambdaExpressions() {
        System.out.println("🚀 Running Lambda Expressions Examples...");
        System.out.println("===============================================");
        LambdaExpressions lambdaExpressions = new LambdaExpressions();
        lambdaExpressions.runAllExamples();
        System.out.println();
    }

    private static void runFunctionalInterfaces() {
        System.out.println("🔧 Running Functional Interfaces Examples...");
        System.out.println("===============================================");
        FunctionalInterfaces functionalInterfaces = new FunctionalInterfaces();
        functionalInterfaces.runAllExamples();
        System.out.println();
    }

    private static void runStreamAPI() {
        System.out.println("🌊 Running Stream API Examples...");
        System.out.println("===============================================");
        StreamAPI streamAPI = new StreamAPI();
        streamAPI.runAllExamples();
        System.out.println();
    }

    private static void runOptionalClass() {
        System.out.println("📦 Running Optional Class Examples...");
        System.out.println("===============================================");
        OptionalClass optionalClass = new OptionalClass();
        optionalClass.runAllExamples();
        System.out.println();
    }

    private static void runMethodReferences() {
        System.out.println("🔗 Running Method References Examples...");
        System.out.println("===============================================");
        MethodReferences methodReferences = new MethodReferences();
        methodReferences.runAllExamples();
        System.out.println();
    }

    private static void runDefaultMethods() {
        System.out.println("⚙️ Running Default Methods Examples...");
        System.out.println("===============================================");
        DefaultMethods defaultMethods = new DefaultMethods();
        defaultMethods.runAllExamples();
        System.out.println();
    }

    private static void runDateTimeAPI() {
        System.out.println("📅 Running Date/Time API Examples...");
        System.out.println("===============================================");
        DateTimeAPI dateTimeAPI = new DateTimeAPI();
        dateTimeAPI.runAllExamples();
        System.out.println();
    }
}
