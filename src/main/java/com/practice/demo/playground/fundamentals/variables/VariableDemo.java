package com.practice.demo.playground.fundamentals.variables;

public class VariableDemo {

    private static int accountCount;

    private int balance;

    public VariableDemo(int balance) {
        this.balance = balance;
        accountCount++;
    }

    public static void main(String[] args) {
        VariableDemo first = new VariableDemo(100);
        VariableDemo second = new VariableDemo(250);

        System.out.println("first balance: " + first.balance);
        System.out.println("second balance: " + second.balance);

        first.balance = 150;
        System.out.println("updated first balance: " + first.balance);
        System.out.println("second balance remains: " + second.balance);

        System.out.println("account count through an instance: " + first.accountCount);
        System.out.println("account count through the class: " + VariableDemo.accountCount);
    }
}
