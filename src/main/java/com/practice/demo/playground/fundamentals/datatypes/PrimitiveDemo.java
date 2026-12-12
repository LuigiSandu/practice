package com.practice.demo.playground.fundamentals.datatypes;

public class PrimitiveDemo {

    public static void main(String[] args) {
        byte small = Byte.MAX_VALUE;
        short medium = Short.MAX_VALUE;
        int whole = 1_000_000;
        long large = 3_000_000_000L;
        float temperature = 36.5F;
        double price = 19.99;
        char letter = 'J';
        boolean active = true;
        int binary = 0b1010;
        int hexadecimal = 0xA;
        int octal = 012;

        System.out.println("byte: " + small);
        System.out.println("short: " + medium);
        System.out.println("int: " + whole);
        System.out.println("long: " + large);
        System.out.println("float: " + temperature);
        System.out.println("double: " + price);
        System.out.println("char: " + letter);
        System.out.println("boolean: " + active);
        System.out.println("binary, hexadecimal and octal literals: "
                + binary + ", " + hexadecimal + ", " + octal);

        System.out.println("int division 5 / 2: " + (5 / 2));
        System.out.println("decimal division 5.0 / 2: " + (5.0 / 2));

        PrimitiveDefaults defaults = new PrimitiveDefaults();
        System.out.println("default byte field: " + defaults.small);
        System.out.println("default short field: " + defaults.medium);
        System.out.println("default int field: " + defaults.number);
        System.out.println("default long field: " + defaults.large);
        System.out.println("default float field: " + defaults.decimal);
        System.out.println("default double field: " + defaults.precise);
        System.out.println("default boolean field: " + defaults.enabled);
        System.out.println("default char field code: " + (int) defaults.character);
        System.out.println("default reference field: " + defaults.reference);
    }

    private static class PrimitiveDefaults {
        private byte small;
        private short medium;
        private int number;
        private long large;
        private float decimal;
        private double precise;
        private boolean enabled;
        private char character;
        private String reference;
    }
}
