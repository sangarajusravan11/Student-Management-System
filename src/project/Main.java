package project;

import java.util.List;
import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        StudentDAO dao = new StudentDAO();
        int choice;

        do {
            System.out.println("\n===== Student Management System =====");
            System.out.println("1. Add Student");
            System.out.println("2. View All Students");
            System.out.println("3. Search Student by ID");
            System.out.println("4. Update Student");
            System.out.println("5. Delete Student");
            System.out.println("0. Exit");
            System.out.print("Enter your choice: ");
            choice = Integer.parseInt(sc.nextLine());

            switch (choice) {
                case 1:
                    addStudent(sc, dao);
                    break;
                case 2:
                    viewAllStudents(dao);
                    break;
                case 3:
                    searchStudent(sc, dao);
                    break;
                case 4:
                    updateStudent(sc, dao);
                    break;
                case 5:
                    deleteStudent(sc, dao);
                    break;
                case 0:
                    System.out.println("Bye!");
                    break;
                default:
                    System.out.println("Invalid choice! Try again.");
            }

        } while (choice != 0);

        sc.close();
    }

    private static void addStudent(Scanner sc, StudentDAO dao) {
        System.out.print("Enter name: ");
        String name = sc.nextLine();

        System.out.print("Enter branch: ");
        String branch = sc.nextLine();

        System.out.print("Enter semester: ");
        int sem = Integer.parseInt(sc.nextLine());

        System.out.print("Enter marks: ");
        double marks = Double.parseDouble(sc.nextLine());

        Student s = new Student(name, branch, sem, marks);
        if (dao.addStudent(s)) {
            System.out.println("Student added successfully!");
        } else {
            System.out.println("Failed to add student.");
        }
    }

    private static void viewAllStudents(StudentDAO dao) {
        List<Student> list = dao.getAllStudents();
        if (list.isEmpty()) {
            System.out.println("No students found.");
        } else {
            System.out.println("---- All Students ----");
            for (Student s : list) {
                System.out.println(s);
            }
        }
    }

    private static void searchStudent(Scanner sc, StudentDAO dao) {
        System.out.print("Enter student ID to search: ");
        int id = Integer.parseInt(sc.nextLine());
        Student s = dao.getStudentById(id);
        if (s == null) {
            System.out.println("Student not found.");
        } else {
            System.out.println("Student details:");
            System.out.println(s);
        }
    }

    private static void updateStudent(Scanner sc, StudentDAO dao) {
        System.out.print("Enter student ID to update: ");
        int id = Integer.parseInt(sc.nextLine());
        Student existing = dao.getStudentById(id);

        if (existing == null) {
            System.out.println("Student not found.");
            return;
        }

        System.out.println("Leave blank to keep old value.");

        System.out.print("Enter name (" + existing.getName() + "): ");
        String name = sc.nextLine();
        if (!name.trim().isEmpty()) existing.setName(name);

        System.out.print("Enter branch (" + existing.getBranch() + "): ");
        String branch = sc.nextLine();
        if (!branch.trim().isEmpty()) existing.setBranch(branch);

        System.out.print("Enter semester (" + existing.getSemester() + "): ");
        String semStr = sc.nextLine();
        if (!semStr.trim().isEmpty()) existing.setSemester(Integer.parseInt(semStr));

        System.out.print("Enter marks (" + existing.getMarks() + "): ");
        String marksStr = sc.nextLine();
        if (!marksStr.trim().isEmpty()) existing.setMarks(Double.parseDouble(marksStr));

        if (dao.updateStudent(existing)) {
            System.out.println("Student updated successfully!");
        } else {
            System.out.println("Failed to update student.");
        }
    }

    private static void deleteStudent(Scanner sc, StudentDAO dao) {
        System.out.print("Enter student ID to delete: ");
        int id = Integer.parseInt(sc.nextLine());
        if (dao.deleteStudent(id)) {
            System.out.println("Student deleted successfully!");
        } else {
            System.out.println("Failed to delete student.");
        }
    }
}