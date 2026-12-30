package objectOrientedProgrammingFundamentals.StaticFinalKeywords;

/*
Sample Program 5: University Student Management
Demonstrate static universityName & displayTotalStudents(), this in constructor, final
rollNumber, and instanceof check before displaying/updating grades.

Hint =>
Keep rollNumber final, track enrolled count statically, and validate instanceof Student.

Explanation =>
Models a Student with shared university branding, immutable roll number, grade updates, and
safe instanceof checks.

* Author: Swara Bhavsar
* Date: 29-12-2026
*/
public class UniversityStudentSystemDemo {
    static class Student {
        private static String universityName = "National Tech University";
        private static int totalStudents = 0;

        private final int rollNumber;
        private String name;
        private String grade;

        public Student(String name, int rollNumber, String grade) {
            this.name = name;
            this.rollNumber = rollNumber;
            this.grade = grade;
            totalStudents++;
        }

        public static void displayTotalStudents() {
            System.out.println("University: " + universityName + " | Enrolled: " + totalStudents);
        }

        public static void updateGradeIfStudent(Object candidate, String newGrade) {
            if (candidate instanceof Student student) {
                student.grade = newGrade;
                System.out.printf("Roll #%d (%s) updated to Grade: %s%n",
                        student.rollNumber, student.name, student.grade);
            } else {
                System.out.println("Object is not a Student instance.");
            }
        }
    }

    public static void main(String[] args) {
        Student s1 = new Student("Rohan", 108, "B");
        Student.updateGradeIfStudent(s1, "A");
        Student.displayTotalStudents();
    }
}
