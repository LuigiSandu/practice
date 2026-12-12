package com.practice.demo.playground.fundamentals.datatypes;

import java.math.BigDecimal;
import java.math.BigInteger;
import java.math.RoundingMode;

public class BigDecimalDemo {

    public static void main(String[] args) {
        System.out.println("double 0.1 + 0.2: " + (0.1 + 0.2));

        BigDecimal first = new BigDecimal("0.1");
        BigDecimal second = new BigDecimal("0.2");
        BigDecimal sum = first.add(second);
        System.out.println("BigDecimal 0.1 + 0.2: " + sum);

        BigDecimal balance = new BigDecimal("100.00");
        BigDecimal updatedBalance = balance.add(new BigDecimal("50.00"));
        System.out.println("original balance (immutable): " + balance);
        System.out.println("updated balance: " + updatedBalance);

        BigDecimal rounded = new BigDecimal("10")
                .divide(new BigDecimal("3"), 2, RoundingMode.HALF_UP);
        System.out.println("10 / 3 rounded to 2 decimal places: " + rounded);

        BigDecimal oneDecimalPlace = new BigDecimal("10.0");
        BigDecimal twoDecimalPlaces = new BigDecimal("10.00");
        System.out.println("equals checks value and scale: " + oneDecimalPlace.equals(twoDecimalPlaces));
        System.out.println("compareTo checks numeric value: " + (oneDecimalPlace.compareTo(twoDecimalPlaces) == 0));

        BigInteger huge = new BigInteger("999999999999999999999999");
        System.out.println("BigInteger plus one: " + huge.add(BigInteger.ONE));
    }
}
