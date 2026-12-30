package objectOrientedProgrammingFundamentals.Inheritance;

/*
Multilevel Inheritance - Sample Problem 2: Educational Course Hierarchy
Chain Course -> OnlineCourse -> PaidOnlineCourse, incrementally adding platform/isRecorded
and fee/discount.

Hint =>
Compute finalFee safely from fee and discount percentage inside PaidOnlineCourse.

Explanation =>
Demonstrates how attributes and display behavior accumulate across a 3-level hierarchy.

* Author: Swara Bhavsar
* Date: 30-12-2026
*/
public class EducationalCourseMultilevel {
    static class Course {
        private String courseName;
        private int durationWeeks;

        public Course(String courseName, int durationWeeks) {
            this.courseName = courseName;
            this.durationWeeks = Math.max(1, durationWeeks);
        }

        public void displayCourse() {
            System.out.println("Course: " + courseName + " | Duration: " + durationWeeks + " weeks");
        }
    }

    static class OnlineCourse extends Course {
        private String platform;
        private boolean isRecorded;

        public OnlineCourse(String courseName, int durationWeeks, String platform, boolean isRecorded) {
            super(courseName, durationWeeks);
            this.platform = platform;
            this.isRecorded = isRecorded;
        }

        @Override
        public void displayCourse() {
            super.displayCourse();
            System.out.println("Platform: " + platform + " | Recorded: " + isRecorded);
        }
    }

    static class PaidOnlineCourse extends OnlineCourse {
        private double fee;
        private double discountPercent;

        public PaidOnlineCourse(String courseName, int durationWeeks, String platform,
                                boolean isRecorded, double fee, double discountPercent) {
            super(courseName, durationWeeks, platform, isRecorded);
            this.fee = Math.max(0.0, fee);
            this.discountPercent = Math.max(0.0, Math.min(100.0, discountPercent));
        }

        public double calculateFinalFee() {
            return fee * (1.0 - discountPercent / 100.0);
        }

        @Override
        public void displayCourse() {
            super.displayCourse();
            System.out.printf("Fee: %.2f | Discount: %.1f%% | Final Fee: %.2f%n",
                    fee, discountPercent, calculateFinalFee());
        }
    }

    public static void main(String[] args) {
        PaidOnlineCourse course = new PaidOnlineCourse(
                "Java Spring Boot", 10, "Coursera", true, 12000.0, 20.0
        );
        course.displayCourse();
    }
}
