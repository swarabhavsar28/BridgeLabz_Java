package objectOrientedProgrammingFundamentals.Inheritance;

/*
Hybrid Inheritance - Sample Problem 1: Restaurant Management System
Person superclass extended by Chef and Waiter, both implementing the Worker interface
(performDuties()).

Hint =>
Combine extends Person with implements Worker to give multiple behaviors without diamond issues.

Explanation =>
Demonstrates hybrid inheritance in Java using class inheritance plus an interface contract.

* Author: Swara Bhavsar
* Date: 30-12-2026
*/
public class RestaurantHybrid {
    interface Worker {
        void performDuties();
    }

    static class Person {
        private String name;
        private int id;

        public Person(String name, int id) {
            this.name = name;
            this.id = id;
        }

        public String getName() { return name; }
        public int getId() { return id; }
    }

    static class Chef extends Person implements Worker {
        private String specialty;

        public Chef(String name, int id, String specialty) {
            super(name, id);
            this.specialty = specialty;
        }

        @Override
        public void performDuties() {
            System.out.println("Chef " + getName() + " (#" + getId()
                    + ") is preparing " + specialty + " dishes.");
        }
    }

    static class Waiter extends Person implements Worker {
        private int sectionNumber;

        public Waiter(String name, int id, int sectionNumber) {
            super(name, id);
            this.sectionNumber = sectionNumber;
        }

        @Override
        public void performDuties() {
            System.out.println("Waiter " + getName() + " (#" + getId()
                    + ") is serving tables in section " + sectionNumber + ".");
        }
    }

    public static void main(String[] args) {
        Worker[] workers = {
                new Chef("Kabir", 11, "Italian"),
                new Waiter("Meera", 24, 3)
        };

        for (Worker worker : workers) {
            worker.performDuties();
        }
    }
}
