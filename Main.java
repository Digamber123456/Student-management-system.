import java.util.List;
import java.util.Scanner;

public class Main {
    private static StudentDAO dao = new StudentDAO();
    private static Scanner sc = new Scanner(System.in);

    public static void main(String[] args) {
        System.out.println("=== Student Management System (Console) ===");
        while (true) {
            showMenu();
            System.out.print("Enter choice: ");
            String input = sc.nextLine();
            int choice;
            try {
                choice = Integer.parseInt(input);
            } catch (NumberFormatException e) {
                System.out.println("Invalid input. Enter number.");
                continue;
            }
            switch (choice) {
                case 1: addStudent(); break;
                case 2: viewStudents(); break;
                case 3: updateStudent(); break;
                case 4: deleteStudent(); break;
                case 5: System.out.println("Exiting..."); System.exit(0); break;
                default: System.out.println("Invalid choice");
            }
        }
    }

    private static void showMenu() {
        System.out.println("\n1. Add Student");
        System.out.println("2. View All Students");
        System.out.println("3. Update Student by ID");
        System.out.println("4. Delete Student by ID");
        System.out.println("5. Exit");
    }

    private static void addStudent() {
        System.out.print("Name: ");
        String name = sc.nextLine();
        System.out.print("Roll No: ");
        String roll = sc.nextLine();
        System.out.print("Course: ");
        String course = sc.nextLine();
        System.out.print("Marks: ");
        int marks;
        try {
            marks = Integer.parseInt(sc.nextLine());
        } catch (NumberFormatException e) {
            System.out.println("Invalid marks. Operation cancelled.");
            return;
        }
        Student s = new Student(name, roll, course, marks);
        boolean ok = dao.addStudent(s);
        System.out.println(ok ? "Student added successfully." : "Failed to add student.");
    }

    private static void viewStudents() {
        List<Student> list = dao.getAllStudents();
        if (list.isEmpty()) {
            System.out.println("No students found.");
            return;
        }
        System.out.println("ID\tName\tRollNo\tCourse\tMarks");
        for (Student s : list) {
            System.out.println(s);
        }
    }

    private static void updateStudent() {
        System.out.print("Enter student ID to update: ");
        int id;
        try {
            id = Integer.parseInt(sc.nextLine());
        } catch (NumberFormatException e) {
            System.out.println("Invalid ID.");
            return;
        }
        Student s = dao.getStudentById(id);
        if (s == null) {
            System.out.println("Student not found.");
            return;
        }
        System.out.println("Leave blank to keep existing value.");
        System.out.print("Name (" + s.getName() + "): ");
        String name = sc.nextLine(); if (!name.isEmpty()) s.setName(name);
        System.out.print("Roll No (" + s.getRollno() + "): ");
        String roll = sc.nextLine(); if (!roll.isEmpty()) s.setRollno(roll);
        System.out.print("Course (" + s.getCourse() + "): ");
        String course = sc.nextLine(); if (!course.isEmpty()) s.setCourse(course);
        System.out.print("Marks (" + s.getMarks() + "): ");
        String marksStr = sc.nextLine();
        if (!marksStr.isEmpty()) {
            try {
                s.setMarks(Integer.parseInt(marksStr));
            } catch (NumberFormatException e) {
                System.out.println("Invalid marks. Update cancelled.");
                return;
            }
        }
        boolean ok = dao.updateStudent(s);
        System.out.println(ok ? "Student updated successfully." : "Failed to update student.");
    }

    private static void deleteStudent() {
        System.out.print("Enter student ID to delete: ");
        int id;
        try {
            id = Integer.parseInt(sc.nextLine());
        } catch (NumberFormatException e) {
            System.out.println("Invalid ID.");
            return;
        }
        boolean ok = dao.deleteStudent(id);
        System.out.println(ok ? "Student deleted successfully." : "Failed to delete student.");
    }
}
