package objectOrientedProgrammingFundamentals.JavaConstructors.AccessModifiers;

/*
Access Modifiers - 1. University Management System
Student with public rollNumber, protected name, private CGPA; public CGPA accessors and
PostgraduateStudent subclass demonstrating protected access.

Hint =>
Access protected name directly inside the subclass and private CGPA via getters/setters.

Explanation =>
Illustrates public, protected, and private field visibility across a class hierarchy.

* Author: Swara Bhavsar
* Date: 26-12-2026
*/
public class UniversityManagementDemo {
    static class Student {
        public int rollNumber;
        protected String name;
        private double cgpa;

        public Student(int rollNumber, String name, double cgpa) {
            this.rollNumber = rollNumber;
            this.name = name;
            setCgpa(cgpa);
        }

        public double getCgpa() { return cgpa; }
        public void setCgpa(double cgpa) {
            if (cgpa < 0.0 || cgpa > 10.0) {
                throw new IllegalArgumentException("CGPA must be between 0.0 and 10.0.");
            }
            this.cgpa = cgpa;
        }
    }

    static class PostgraduateStudent extends Student {
        public PostgraduateStudent(int rollNumber, String name, double cgpa) {
            super(rollNumber, name, cgpa);
        }

        public void displaySummary() {
            System.out.printf("PG Student #%d: %s | CGPA: %.2f%n", rollNumber, name, getCgpa());
        }
    }

    public static void main(String[] args) {
        PostgraduateStudent pg = new PostgraduateStudent(502, "Meera", 9.1);
        pg.displaySummary();
    }
}
