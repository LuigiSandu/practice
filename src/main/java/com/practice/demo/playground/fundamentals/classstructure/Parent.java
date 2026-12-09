package com.practice.demo.playground.fundamentals.classstructure;

public class Parent {
    static int parentStaticField = logStatic("Parent static field");

    static {
        System.out.println("Parent static block");
    }

    int parentInstanceField = logInstance("Parent instance field");

    {
        System.out.println("Parent instance block");
    }

    public Parent() {
        System.out.println("Parent constructor");
    }

    private static int logStatic(String message) {
        System.out.println(message);
        return 0;
    }

    private int logInstance(String message) {
        System.out.println(message);
        return 0;
    }
}