package com.practice.demo.playground.fundamentals.datatypes;

import java.util.Objects;

public class WrapperDemo {

    public static void main(String[] args) {
        Integer boxed = 10;
        int unboxed = boxed;
        System.out.println("autoboxed Integer: " + boxed);
        System.out.println("unboxed int: " + unboxed);

        Integer cachedA = 100;
        Integer cachedB = 100;
        Integer otherA = 200;
        Integer otherB = 200;
        System.out.println("cached wrapper identity (100): " + (cachedA == cachedB));
        System.out.println("wrapper identity (200), implementation-dependent: " + (otherA == otherB));
        System.out.println("wrapper value equality (200): " + otherA.equals(otherB));
        System.out.println("wrapper compared with primitive (unboxing): " + (otherA == 200));

        Integer missing = null;
        System.out.println("null-safe equality: " + Objects.equals(missing, boxed));
        try {
            int invalid = missing;
            System.out.println("unboxed null: " + invalid);
        } catch (NullPointerException exception) {
            System.out.println("unboxing null throws: " + exception);
        }

        int parsed = Integer.parseInt("123");
        Integer valueOf = Integer.valueOf("123");
        System.out.println("parseInt returns primitive int: " + parsed);
        System.out.println("valueOf returns Integer: " + valueOf);
    }
}
