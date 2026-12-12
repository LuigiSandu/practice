package com.practice.demo.playground.fundamentals.datatypes;

public class CastingDemo {

    public static void main(String[] args) {
        int count = 100;
        long widened = count;
        double decimal = widened;
        System.out.println("int widened to long and double: " + decimal);

        double measurement = 19.99;
        int truncated = (int) measurement;
        System.out.println("double narrowed to int: " + truncated);

        byte original = 127;
        byte wrapped = (byte) (original + 1);
        System.out.println("narrowed byte after 127 + 1: " + wrapped);

        byte first = 10;
        byte second = 20;
        int promotedSum = first + second;
        byte narrowedSum = (byte) (first + second);
        System.out.println("byte + byte is promoted to int: " + promotedSum);
        System.out.println("explicitly narrowed sum: " + narrowedSum);

        int wholeDivision = 5 / 2;
        double decimalDivision = 5.0 / 2;
        System.out.println("integer division: " + wholeDivision);
        System.out.println("floating-point division: " + decimalDivision);

        double approximate = 16_777_217;
        float losesPrecision = (float) approximate;
        System.out.println("double widened from int: " + approximate);
        System.out.println("same value narrowed to float: " + losesPrecision);
    }
}
