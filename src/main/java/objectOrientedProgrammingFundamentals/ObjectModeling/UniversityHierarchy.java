package objectOrientedProgrammingFundamentals.ObjectModeling;

/*
Self Problem 2: University with Faculties and Departments (Composition and Aggregation)
University owns Departments (composition) while aggregating independent Faculty members.

Hint =>
Clear departments on university deletion, but keep Faculty references alive outside it.

Explanation =>
Contrasts composition (Department) against aggregation (Faculty) in a single hierarchy.

* Author: Swara Bhavsar
* Date: 30-12-2026
*/
import java.util.ArrayList;
import java.util.List;

public class UniversityHierarchy {
    static class Faculty {
        private final String name;
        private final String specialization;

        public Faculty(String name, String specialization) {
            this.name = name;
            this.specialization = specialization;
        }

        public String getName() { return name; }
        public String getSpecialization() { return specialization; }
    }

    static class University {
        private final String name;
        private List<Department> departments = new ArrayList<>();
        private final List<Faculty> faculties = new ArrayList<>();

        public University(String name) {
            this.name = name;
        }

        public Department createDepartment(String deptName) {
            Department dept = new Department(deptName);
            departments.add(dept);
            return dept;
        }

        public void addFaculty(Faculty faculty) {
            if (faculty != null && !faculties.contains(faculty)) {
                faculties.add(faculty);
            }
        }

        public void deleteUniversity() {
            if (departments != null) {
                departments.clear();
                departments = null;
            }
            System.out.println("University \"" + name + "\" deleted (departments removed).");
        }

        public void displayFaculties() {
            System.out.println("Faculty members associated with " + name + ":");
            for (Faculty f : faculties) {
                System.out.println("  - " + f.getName() + " [" + f.getSpecialization() + "]");
            }
        }

        static class Department {
            private final String name;

            Department(String name) {
                this.name = name;
            }

            public String getName() { return name; }
        }
    }

    public static void main(String[] args) {
        Faculty profRao = new Faculty("Dr. Rao", "Distributed Systems");
        University uni = new University("Southern Tech University");
        uni.createDepartment("Computer Science");
        uni.addFaculty(profRao);

        uni.displayFaculties();
        uni.deleteUniversity();
        System.out.println("Independent faculty still exists: " + profRao.getName());
    }
}
