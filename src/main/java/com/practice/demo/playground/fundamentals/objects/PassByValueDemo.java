package com.practice.demo.playground.fundamentals.objects;

public class PassByValueDemo {

    public static void main(String[] args) {
        int primitive = 100;
        modifyPrimitive(primitive);
        // Primitive reassignment inside the method does not affect this variable.
        System.out.println("primitive after modifyPrimitive: " + primitive);

        Account account = new Account(100);
        modifyObject(account);
        // The copied reference still points to the original object, so mutation is visible.
        System.out.println("balance after modifyObject: " + account.getBalance());

        replaceReference(account);
        // Reassigning the parameter creates a new local reference; it does not reassign account.
        System.out.println("balance after replaceReference: " + account.getBalance());
    }

    private static void modifyPrimitive(int value) {
        value = 200;
    }

    private static void modifyObject(Account account) {
        account.deposit(50);
    }

    private static void replaceReference(Account account) {
        account = new Account(500);
    }

    private static class Account {
        private int balance;

        private Account(int balance) {
            this.balance = balance;
        }

        private void deposit(int amount) {
            balance += amount;
        }

        private int getBalance() {
            return balance;
        }
    }
}
