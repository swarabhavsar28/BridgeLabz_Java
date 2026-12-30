package objectOrientedProgrammingFundamentals.JavaConstructors.InstanceVsClass;

/*
Instance vs Class - 2. Online Course Management
Design a Course class with instance variables (courseName, duration, fee) and shared
instituteName, plus display and updateInstituteName() methods.

Hint =>
Use a static setter/updater for instituteName.

Explanation =>
Shows how updating a static field reflects across all course instances.

* Author: Swara Bhavsar
* Date: 26-12-2026
*/
public class OnlineCourseManagementDemo {
    static class Course {
        private String courseName;
        private int durationWeeks;
        private double fee;
        private static String instituteName = "BridgeLabz";

        public Course(String courseName, int durationWeeks, double fee) {
            this.courseName = courseName;
            this.durationWeeks = durationWeeks;
            this.fee = fee;
        }

        public void displayCourseDetails() {
            System.out.printf("Institute: %s | Course: %s | Weeks: %d | Fee: %.2f%n",
                    instituteName, courseName, durationWeeks, fee);
        }

        public static void updateInstituteName(String newName) {
            instituteName = newName;
        }
    }

    public static void main(String[] args) {
        Course c1 = new Course("Java Backend", 12, 15000.0);
        c1.displayCourseDetails();
        Course.updateInstituteName("BridgeLabz Academy");
        c1.displayCourseDetails();
    }
}
