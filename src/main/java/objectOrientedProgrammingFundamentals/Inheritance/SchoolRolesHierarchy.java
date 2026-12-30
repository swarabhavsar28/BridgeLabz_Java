package objectOrientedProgrammingFundamentals.Inheritance;

/*
Hierarchical Inheritance - Sample Problem 2: School System with Different Roles
Person superclass extended by Teacher, Student, and Staff, each implementing displayRole().

Hint =>
Keep name and age in Person; add role-specific fields in each subclass.

Explanation =>
Demonstrates hierarchical inheritance modeling distinct roles in a school.

* Author: Swara Bhavsar
* Date: 30-12-2026
*/
public class SchoolRolesHierarchy {
    static class Person {
        private String name;
        private int age;

        public Person(String name, int age) {
            this.name = name;
            this.age = Math.max(0, age);
        }

        public String getName() { return name; }
        public int getAge() { return age; }

        public void displayRole() {
            System.out.println(name + " (" + age + ") - School Member");
        }
    }

    static class Teacher extends Person {
        private String subject;

        public Teacher(String name, int age, String subject) {
            super(name, age);
            this.subject = subject;
        }

        @Override
        public void displayRole() {
            System.out.println(getName() + " (" + getAge() + ") - Teacher of " + subject);
        }
    }

    static class Student extends Person {
        private String grade;

        public Student(String name, int age, String grade) {
            super(name, age);
            this.grade = grade;
        }

        @Override
        public void displayRole() {
            System.out.println(getName() + " (" + getAge() + ") - Student in Grade " + grade);
        }
    }

    static class Staff extends Person {
        private String department;

        public Staff(String name, int age, String department) {
            super(name, age);
            this.department = department;
        }

        @Override
        public void displayRole() {
            System.out.println(getName() + " (" + getAge() + ") - Staff in " + department);
        }
    }

    public static void main(String[] args) {
        Person[] people = {
                new Teacher("Dr. Iyer", 42, "Computer Science"),
                new Student("Ananya", 19, "12th"),
                new Staff("Ramesh", 35, "Administration")
        };

        for (Person p : people) {
            p.displayRole();
        }
    }
}