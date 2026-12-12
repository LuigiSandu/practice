package com.practice.demo.playground.fundamentals.objects;

import java.util.HashSet;
import java.util.Objects;
import java.util.Set;

public class EqualityDemo {

    public static void main(String[] args) {
        Account a = new Account("RO123", 100);
        Account b = new Account("RO123", 500);

        // == compares references and therefore identity.
        System.out.println("a == b: " + (a == b));

        // equals compares account numbers, so these objects are logically equal.
        System.out.println("a.equals(b): " + a.equals(b));

        // HashSet uses hashCode to find a bucket and equals to identify duplicates.
        Set<Account> accounts = new HashSet<>();
        accounts.add(a);
        accounts.add(b);
        System.out.println("HashSet size: " + accounts.size()); // 1
    }

    private static class Account {
        private final String accountNumber;
        private int balance;

        private Account(String accountNumber, int balance) {
            this.accountNumber = accountNumber;
            this.balance = balance;
        }

        @Override
        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Account account)) {
                return false;
            }
            // accountNumber is stable and is the equality-relevant field.
            return Objects.equals(accountNumber, account.accountNumber);
        }

        @Override
        public int hashCode() {
            return Objects.hash(accountNumber);
        }

        @Override
        public String toString() {
            return "Account{accountNumber='" + accountNumber + "', balance=" + balance + "}";
        }
    }
}
