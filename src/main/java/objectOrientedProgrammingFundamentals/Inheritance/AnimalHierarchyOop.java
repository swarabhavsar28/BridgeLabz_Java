package objectOrientedProgrammingFundamentals.Inheritance;

/*
Assisted Problem 1: Animal Hierarchy
Create a hierarchy where Animal is the superclass, and Dog, Cat, and Bird are subclasses.
Each subclass provides a unique implementation of makeSound().

Hint =>
Use private/protected fields in Animal, call super() in subclasses, and annotate overridden
methods with @Override to leverage runtime polymorphism.

Explanation =>
Demonstrates basic inheritance, method overriding, and dynamic dispatch by invoking
makeSound() on Animal references holding Dog, Cat, and Bird objects.

* Author: Swara Bhavsar
* Date: 30-12-2026
*/
public class AnimalHierarchyOop {
    static class Animal {
        private String name;
        private int age;

        public Animal(String name, int age) {
            this.name = name;
            this.age = Math.max(0, age);
        }

        public String getName() { return name; }
        public int getAge() { return age; }

        public void makeSound() {
            System.out.println(name + " makes a generic animal sound.");
        }
    }

    static class Dog extends Animal {
        public Dog(String name, int age) {
            super(name, age);
        }

        @Override
        public void makeSound() {
            System.out.println(getName() + " (" + getAge() + " yrs) says: Woof! Woof!");
        }
    }

    static class Cat extends Animal {
        public Cat(String name, int age) {
            super(name, age);
        }

        @Override
        public void makeSound() {
            System.out.println(getName() + " (" + getAge() + " yrs) says: Meow!");
        }
    }

    static class Bird extends Animal {
        public Bird(String name, int age) {
            super(name, age);
        }

        @Override
        public void makeSound() {
            System.out.println(getName() + " (" + getAge() + " yrs) says: Chirp! Chirp!");
        }
    }

    public static void main(String[] args) {
        Animal[] animals = {
                new Dog("Bruno", 3),
                new Cat("Misty", 2),
                new Bird("Kiwi", 1)
        };

        for (Animal animal : animals) {
            animal.makeSound();
        }
    }
}
