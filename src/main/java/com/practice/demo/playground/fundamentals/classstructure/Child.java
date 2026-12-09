package com.practice.demo.playground.fundamentals.classstructure;

public class Child extends Parent {
    static int childStaticField = logStatic("Child static field");

    static {
        System.out.println("Child static block");
    }

    int childInstanceField = logInstance("Child instance field");

    {
        System.out.println("Child instance block");
    }

    public Child() {
        super();
        System.out.println("Child constructor");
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
