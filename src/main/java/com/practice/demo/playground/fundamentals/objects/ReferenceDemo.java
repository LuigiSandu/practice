package com.practice.demo.playground.fundamentals.objects;

public class ReferenceDemo {

    public static void main(String[] args) {
        // new creates a separate object on the heap.
        Account first = new Account(100);
        Account independent = new Account(100);

        // Assignment copies the reference, so alias and first refer to the same object.
        Account alias = first;

        alias.deposit(50);

        System.out.println("first balance after alias mutation: " + first.getBalance());
        System.out.println("independent balance: " + independent.getBalance());
        System.out.println("alias == first: " + (alias == first)); // true: same object
        System.out.println("first == independent: " + (first == independent)); // false: different objects

        // A reference can be cleared. It does not immediately destroy the object;
        // garbage collection only happens when no references to the object remain.
        alias = null;
        System.out.println("alias after clearing it: " + alias);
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
