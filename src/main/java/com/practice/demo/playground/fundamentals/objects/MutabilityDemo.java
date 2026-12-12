package com.practice.demo.playground.fundamentals.objects;

public class MutabilityDemo {

    public static void main(String[] args) {
        // final prevents reassignment of this reference.
        final Account account = new Account(100);
        account.deposit(50);
        System.out.println("mutable object through final reference: " + account.getBalance());

        // Uncommenting the next line would fail compilation:
        // account = new Account(500);

        String text = "Hello";
        text.concat(" World"); // Returns a new String, but text is not reassigned.
        System.out.println("text after concat without reassignment: " + text);

        text = text.concat(" World"); // Reassignment keeps the new, concatenated String.
        System.out.println("text after concat with reassignment: " + text);

        // Demonstrate null behavior in a controlled way.
        Account missing = null;
        try {
            missing.deposit(50);
        } catch (NullPointerException exception) {
            System.out.println("Calling an instance method on null throws: " + exception);
        }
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
