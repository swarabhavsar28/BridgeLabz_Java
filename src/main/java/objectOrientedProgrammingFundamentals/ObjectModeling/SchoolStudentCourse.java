package objectOrientedProgrammingFundamentals.ObjectModeling;

/*
Self Problem 1: School and Students with Courses (Association and Aggregation)
Model School aggregating Students with a many-to-many association between Students and Courses.

Hint =>
Maintain bidirectional enrollment lists so both students and courses can list their counterparts.

Explanation =>
Combines aggregation (School -> Student) with many-to-many association (Student <-> Course).

* Author: Swara Bhavsar
* Date: 30-12-2026
*/
import java.util.ArrayList;
import java.util.List;

public class SchoolStudentCourse {
    static class Course {
        private final String code;
        private final String title;
        private final List<Student> enrolledStudents = new ArrayList<>();

        public Course(String code, String title) {
            this.code = code;
            this.title = title;
        }

        public String getCode() { return code; }
        public String getTitle() { return title; }

        void addStudentInternal(Student student) {
            if (!enrolledStudents.contains(student)) {
                enrolledStudents.add(student);
            }
        }

        public void displayEnrolledStudents() {
            System.out.println("Course " + code + " (" + title + ") students:");
            for (Student s : enrolledStudents) {
                System.out.println("  - " + s.getName());
            }
        }
    }

    static class Student {
        private final String name;
        private final List<Course> courses = new ArrayList<>();

        public Student(String name) {
            this.name = name;
        }

        public String getName() { return name; }

        public void enroll(Course course) {
            if (course != null && !courses.contains(course)) {
                courses.add(course);
                course.addStudentInternal(this);
            }
        }

        public void displayCourses() {
            System.out.println("Courses for " + name + ":");
            for (Course c : courses) {
                System.out.println("  - " + c.getCode() + ": " + c.getTitle());
            }
        }
    }

    static class School {
        private final String name;
        private final List<Student> students = new ArrayList<>();

        public School(String name) {
            this.name = name;
        }

        public void admitStudent(Student student) {
            if (student != null && !students.contains(student)) {
                students.add(student);
            }
        }

        public void displayRoster() {
            System.out.println("School: " + name + " (" + students.size() + " students)");
        }
    }

    public static void main(String[] args) {
        School school = new School("Greenwood High");
        Student s1 = new Student("Rohan");
        Student s2 = new Student("Meera");
        Course javaCourse = new Course("CS201", "OOP in Java");
        Course dsaCourse = new Course("CS202", "Data Structures");

        school.admitStudent(s1);
        school.admitStudent(s2);

        s1.enroll(javaCourse);
        s1.enroll(dsaCourse);
        s2.enroll(javaCourse);

        school.displayRoster();
        s1.displayCourses();
        javaCourse.displayEnrolledStudents();
    }
}
