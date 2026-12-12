package com.practice.demo.playground.fundamentals.objects;

public class CopyDemo {

    public static void main(String[] args) {
        Customer original = new Customer("Maria", new Address("Bucharest"));

        // The shallow copy shares the mutable Address object.
        Customer shallow = new Customer(original, false);
        shallow.address.city = "Cluj";
        System.out.println("after shallow copy mutation:");
        System.out.println("original: " + original);
        System.out.println("shallow:  " + shallow);

        Customer deepSource = new Customer("Andrei", new Address("Iasi"));

        // The deep copy creates a separate Address object.
        Customer deep = new Customer(deepSource, true);
        deep.address.city = "Timisoara";
        System.out.println("after deep copy mutation:");
        System.out.println("deep source: " + deepSource);
        System.out.println("deep copy:   " + deep);
    }

    private static class Address {
        private String city;

        private Address(String city) {
            this.city = city;
        }

        private Address(Address other) {
            // Copy the nested mutable state instead of sharing it.
            this.city = other.city;
        }

        @Override
        public String toString() {
            return city;
        }
    }

    private static class Customer {
        private final String name;
        private Address address;

        private Customer(String name, Address address) {
            this.name = name;
            this.address = address;
        }

        private Customer(Customer other, boolean deep) {
            this.name = other.name;
            this.address = deep ? new Address(other.address) : other.address;
        }

        @Override
        public String toString() {
            return "Customer{name='" + name + "', address=" + address + "}";
        }
    }
}
