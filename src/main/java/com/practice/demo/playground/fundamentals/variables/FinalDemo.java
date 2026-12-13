package com.practice.demo.playground.fundamentals.variables;

import java.util.ArrayList;
import java.util.List;

public class FinalDemo {

    private static final int MAX_RETRIES = 3;
    private static final String DEFAULT_CURRENCY = "RON";

    private final String accountNumber;

    public FinalDemo(String accountNumber) {
        this.accountNumber = accountNumber;
    }

    public static void main(String[] args) {
        final int retryCount = 2;
        System.out.println("final primitive: " + retryCount);
        // retryCount = 3; // Compilation error: a final variable cannot be reassigned

        final List<String> names = new ArrayList<>();
        names.add("John");
        names.add("Maria");
        System.out.println("mutable object referenced by final variable: " + names);
        // names = new ArrayList<>(); // Compilation error: final reference cannot be reassigned

        FinalDemo account = new FinalDemo("ACC-001");
        System.out.println("blank final field initialized in constructor: " + account.accountNumber);
        // account.accountNumber = "ACC-002"; // Compilation error: final field cannot be reassigned

        int capturedValue = 10;
        Runnable task = () -> System.out.println("effectively final capture: " + capturedValue);
        task.run();
        // capturedValue = 20; // Compilation error context: this would stop the variable from being effectively final

        System.out.println("constant values: " + MAX_RETRIES + ", " + DEFAULT_CURRENCY);
    }
}
