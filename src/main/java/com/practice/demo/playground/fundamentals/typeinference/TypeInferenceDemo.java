package com.practice.demo.playground.fundamentals.typeinference;

import java.util.ArrayList;
import java.util.List;
import java.util.function.BiFunction;

public class TypeInferenceDemo {

    static void main(String[] args) {
        primitiveAndReferenceInference();
        incompatibleAssignments();
        collectionInference();
        methodReturnInference();
        finalVarInference();
        nullAndArrayInference();
        loopInference();
        lambdaParameterInference();
    }

    private static void primitiveAndReferenceInference() {
        var number = 100;
        var longNumber = 100L;
        var price = 10.5f;
        var active = true;
        var name = "John";
        var account = new Account("ACC-001", 500);

        System.out.println("Primitive inference:");
        System.out.println(number + " (" + Integer.valueOf(number).getClass().getSimpleName() + ")");
        System.out.println(longNumber + " (" + Long.valueOf(longNumber).getClass().getSimpleName() + ")");
        System.out.println(price + " (" + Float.valueOf(price).getClass().getSimpleName() + ")");
        System.out.println(active + " (" + Boolean.valueOf(active).getClass().getSimpleName() + ")");
        System.out.println("Reference inference: " + name + ", " + account);
    }

    private static void incompatibleAssignments() {
        var number = 10;
        number = 20;
        System.out.println("Reassignment with the inferred int type: " + number);

        // number = "Hello"; // Compilation error: number has inferred type int
        // var value; // Compilation error: ordinary var declarations need an initializer
        // var unknown = null; // Compilation error: null alone provides no type
        // var x = 10, y = 20; // Compilation error: multiple var declarators are not allowed
    }

    private static void collectionInference() {
        var diamondArrayList = new ArrayList<>();
        diamondArrayList.add("John");
        diamondArrayList.add(100);
        diamondArrayList.add(true);

        var typedArrayList = new ArrayList<String>();
        typedArrayList.add("John");
        // typedArrayList.add(100); // Compilation error: the element type is String

        List<String> interfaceList = new ArrayList<>();
        interfaceList = new java.util.LinkedList<>();

        var concreteArrayList = new ArrayList<String>();
        // concreteArrayList = new java.util.LinkedList<String>(); // Compilation error: concrete type is ArrayList<String>

        System.out.println("ArrayList<> inference: " + diamondArrayList);
        System.out.println("ArrayList<String> inference: " + typedArrayList);
        System.out.println("List interface reassignment: " + interfaceList);
        System.out.println("Concrete ArrayList reassignment is not allowed");
    }

    private static void methodReturnInference() {
        var names = getNames();
        names.add("Maria");

        System.out.println("Method return inferred as List<String>: " + names);
    }

    private static void finalVarInference() {
        final var amount = 100;
        // amount = 200; // Compilation error: final prevents reassignment

        final var names = new ArrayList<String>();
        names.add("John");
        System.out.println("final var permits object mutation: " + names);
        // names = new ArrayList<String>(); // Compilation error: final prevents reference reassignment
    }

    private static void nullAndArrayInference() {
        var account = new Account("ACC-002", 750);
        account = null;
        System.out.println("Account variable reassigned to null: " + account);

        var existingAccount = (Account) null;
        System.out.println("Cast initializer provides a type: " + existingAccount);

        var numbers = new int[]{1, 2, 3};
        int[] otherNumbers = {4, 5, 6};
        // var values = {1, 2, 3}; // Compilation error: array initializer is not allowed with var

        System.out.println("int[] inferred from new int[]: " + java.util.Arrays.toString(numbers));
        System.out.println("Explicit int[] initializer: " + java.util.Arrays.toString(otherNumbers));
    }

    private static void loopInference() {
        var sum = 0;
        for (var i = 0; i < 3; i++) {
            sum += i;
        }

        var names = List.of("John", "Alex", "Maria");
        var index = 0;
        for (var name : names) {
            index++;
            System.out.println("Enhanced for value " + index + ": " + name);
        }

        System.out.println("Traditional for result: " + sum);
    }

    private static void lambdaParameterInference() {
        BiFunction<Integer, Integer, Integer> add = (var a, var b) -> a + b;
        // var task = () -> System.out.println("Hello"); // Compilation error: no target type
        Runnable task = () -> System.out.println("Targeted lambda: Hello");

        System.out.println("Lambda parameter inference: " + add.apply(10, 20));
        task.run();
    }

    private static List<String> getNames() {
        return new ArrayList<>(List.of("John", "Alex"));
    }

    private record Account(String accountNumber, int balance) {
    }
}
