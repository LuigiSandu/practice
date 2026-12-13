package com.practice.demo.playground.fundamentals.variables;

public class ScopeDemo {

    private static int staticField;
    private int instanceField;
    private String referenceField;

     static void main(String[] args) {
        ScopeDemo defaults = new ScopeDemo();
        System.out.println("static field default: " + staticField);
        System.out.println("instance field default: " + defaults.instanceField);
        System.out.println("reference field default: " + defaults.referenceField);

        int number;
        number = 10;
        System.out.println("definitely assigned local variable: " + number);
        // int unassigned;
        // System.out.println(unassigned); // Compilation error: local variable may not have been initialized

        int outer = 10;
        if (outer > 5) {
            int inner = 20;
            System.out.println("nested block sum: " + (outer + inner));
        }
        // System.out.println(inner); // Compilation error: inner is outside its block scope

        for (int loopValue = 1; loopValue <= 3; loopValue++) {
            System.out.println("loop value: " + loopValue);
        }
        // System.out.println(loopValue); // Compilation error: loop variable is out of scope

        int shadowed = 30;
        {
            int shadowedBlock = 40;
            System.out.println("block variable: " + shadowedBlock);
        }
        System.out.println("outer variable after block: " + shadowed);
    }
}
