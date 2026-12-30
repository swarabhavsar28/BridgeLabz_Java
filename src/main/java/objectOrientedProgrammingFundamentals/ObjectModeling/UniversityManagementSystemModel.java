package objectOrientedProgrammingFundamentals.ObjectModeling;

/*
Self Problem 5: University Management System
Model Student, Professor, and Course interactions with enrollCourse() and assignProfessor().

Hint =>
Keep course enrollment and professor assignment synchronized through helper methods.

Explanation =>
Demonstrates association and aggregation across students, professors, and courses.

* Author: Swara Bhavsar
* Date: 30-12-2026
*/
import java.util.ArrayList;
import java.util.List;

public class UniversityManagementSystemModel {
    static class Professor {
        private final String name;
        private final List<Course> coursesTaught = new ArrayList<>();

        public Professor(String name) {
            this.name = name;
        }

        public String getName() { return name; }

        void addCourse(Course course) {
            if (!coursesTaught.contains(course)) {
                coursesTaught.add(course);
            }
        }
    }

    static class Course {
        private final String code;
        private final String title;
        private Professor instructor;
        private final List<Student> students = new ArrayList<>();

        public Course(String code, String title) {
            this.code = code;
            this.title = title;
        }

        public void assignProfessor(Professor professor) {
            this.instructor = professor;
            if (professor != null) {
                professor.addCourse(this);
            }
        }

        void addStudent(Student student) {
            if (!students.contains(student)) {
                students.add(student);
            }
        }

        public void displayDetails() {
            String profName = (instructor != null) ? instructor.getName() : "Unassigned";
            System.out.println("Course " + code + " (" + title + ") | Instructor: " + profName
                    + " | Enrolled: " + students.size());
        }
    }

    static class Student {
        private final String name;
        private final List<Course> enrolledCourses = new ArrayList<>();

        public Student(String name) {
            this.name = name;
        }

        public void enrollCourse(Course course) {
            if (course != null && !enrolledCourses.contains(course)) {
                enrolledCourses.add(course);
                course.addStudent(this);
            }
        }
    }

    public static void main(String[] args) {
        Professor prof = new Professor("Dr. Kulkarni");
        Course oop = new Course("CS301", "Object Modeling");
        Student s1 = new Student("Vikram");

        oop.assignProfessor(prof);
        s1.enrollCourse(oop);
        oop.displayDetails();
    }
}
