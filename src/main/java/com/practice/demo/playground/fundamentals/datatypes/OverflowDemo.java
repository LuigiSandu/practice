package com.practice.demo.playground.fundamentals.datatypes;

public class OverflowDemo {

    public static void main(String[] args) {
        int max = Integer.MAX_VALUE;
        int wrapped = max + 1;
        System.out.println("Integer.MAX_VALUE + 1 wraps to: " + wrapped);

        try {
            int checked = Math.addExact(max, 1);
            System.out.println("checked addition: " + checked);
        } catch (ArithmeticException exception) {
            System.out.println("Math.addExact detected overflow: " + exception);
        }

        int left = 1_000_000;
        int right = 3_000;
        int overflowedProduct = left * right;
        long widerProduct = (long) left * right;
        System.out.println("int multiplication wraps to: " + overflowedProduct);
        System.out.println("multiplication after widening: " + widerProduct);

        try {
            int checkedProduct = Math.multiplyExact(left, right);
            System.out.println("checked multiplication: " + checkedProduct);
        } catch (ArithmeticException exception) {
            System.out.println("Math.multiplyExact detected overflow: " + exception);
        }
    }
}
