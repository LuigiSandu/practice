package com.practice.demo.playground.fundamentals.variables;

public class ShadowingDemo {

    private int balance;

    public ShadowingDemo(int balance) {
        this.balance = balance;
    }

    public void updateBalance(int balance) {
        System.out.println("parameter balance: " + balance);
        System.out.println("field balance: " + this.balance);
        this.balance = balance;
    }

    public int getBalance() {
        return balance;
    }

    public static void main(String[] args) {
        ShadowingDemo account = new ShadowingDemo(100);
        System.out.println("initial field balance: " + account.getBalance());

        account.updateBalance(225);
        System.out.println("updated field balance: " + account.getBalance());

        int number = 10;
        if (number > 5) {
            // int number = 20; // Compilation error: cannot redeclare a local variable in overlapping scope
            System.out.println("outer number remains visible: " + number);
        }
    }
}
