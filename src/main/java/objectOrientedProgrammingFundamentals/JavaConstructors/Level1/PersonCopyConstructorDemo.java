package objectOrientedProgrammingFundamentals.JavaConstructors.Level1;

/*
Level 1 - 3. Person Class (Copy Constructor)
Create a Person class with a copy constructor that clones another person's attributes.

Hint =>
Copy each attribute from the source Person in Person(Person other).

Explanation =>
Demonstrates object cloning via a copy constructor with null safety.

* Author: Swara Bhavsar
* Date: 26-12-2026
*/
public class PersonCopyConstructorDemo {
    static class Person {
        private String name;
        private int age;

        public Person(String name, int age) {
            this.name = name;
            this.age = age;
        }

        public Person(Person other) {
            if (other == null) {
                throw new IllegalArgumentException("Source Person cannot be null.");
            }
            this.name = other.name;
            this.age = other.age;
        }

        public void displayPerson() {
            System.out.println("Person: " + name + " (" + age + ")");
        }
    }

    public static void main(String[] args) {
        Person original = new Person("Ananya", 22);
        Person clone = new Person(original);
        original.displayPerson();
        clone.displayPerson();
    }
}
