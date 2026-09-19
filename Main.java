import java.util.ArrayList;
import java.util.Scanner;

public class Main {

    public static int getInt(Scanner scan, String message) {

        while (true) {

            System.out.print(message);

            if (scan.hasNextInt()) {
                int value = scan.nextInt();
                scan.nextLine();
                return value;
            }

            System.out.println("Please enter a valid number.");
            scan.nextLine();
        }
    }

    public static double getDouble(Scanner scan, String message) {

        while (true) {

            System.out.print(message);

            if (scan.hasNextDouble()) {
                double value = scan.nextDouble();
                scan.nextLine();
                return value;
            }

            System.out.println("Please enter a valid number.");
            scan.nextLine();
        }
    }

    public static double getMarks(Scanner scan) {

        while (true) {

            double marks = getDouble(scan, "Enter Student Marks: ");

            if (marks >= 0 && marks <= 100) {
                return marks;
            }

            System.out.println("Marks must be between 0 and 100.");
        }
    }

    public static boolean idExists(ArrayList<Student> students, int id) {

        for (Student s : students) {

            if (s.id == id) {
                return true;
            }
        }

        return false;
    }

    public static String getName(Scanner scan, String message) {

        while (true) {

            System.out.print(message);

            String name = scan.nextLine();

            if (!name.trim().isEmpty()) {
                return name;
            }

            System.out.println("Name cannot be empty.");
        }
    }

    public static int getAge(Scanner scan) {

        while (true) {

            int age = getInt(scan, "Enter Student Age: ");

            if (age > 0 && age <= 100) {
                return age;
            }

            System.out.println("Age must be between 1 and 100.");
        }
    }

    public static String getCourse(Scanner scan, String message) {

        while (true) {

            System.out.print(message);

            String course = scan.nextLine();

            if (!course.trim().isEmpty()) {
                return course;
            }

            System.out.println("Course cannot be empty.");
        }
    }

    public static void main(String[] args) {

        Scanner scan = new Scanner(System.in);

        ArrayList<Student> students = new ArrayList<>();

        int choice;

        do {

            System.out.println("\n===== STUDENT MANAGEMENT SYSTEM =====");
            System.out.println("1. Add Student");
            System.out.println("2. View Students");
            System.out.println("3. Search Student");
            System.out.println("4. Update Student");
            System.out.println("5. Delete Student");
            System.out.println("6. Exit");

            choice = getInt(scan, "Enter your choice: ");

            switch (choice) {

                case 1:

                    int id = getInt(scan, "Enter Student ID: ");

                    if (idExists(students, id)) {
                        System.out.println("Student ID already exists!");
                        break;
                    }

                    String name = getName(
                            scan,
                            "Enter Student Name: ");

                    int age = getAge(scan);

                    String course = getCourse(
                            scan,
                            "Enter Student Course: ");

                    double marks = getMarks(scan);

                    Student student = new Student(
                            id, name, age, course, marks);

                    students.add(student);

                    System.out.println("Student added successfully!");

                    break;

                case 2:

                    System.out.println("\n================ STUDENT LIST ================");

                    if (students.isEmpty()) {

                        System.out.println("No students found.");

                    } else {

                        System.out.printf(
                                "%-8s %-20s %-6s %-25s %-8s%n",
                                "ID",
                                "Name",
                                "Age",
                                "Course",
                                "Marks");

                        System.out.println(
                                "---------------------------------------------------------------");

                        for (Student s : students) {
                            s.displayTableRow();
                        }
                    }

                    break;

                case 3:

                    int searchId = getInt(
                            scan,
                            "Enter Student ID to search: ");

                    boolean found = false;

                    for (Student s : students) {

                        if (s.id == searchId) {
                            System.out.println("\nStudent found!");
                            s.displayStudent();
                            found = true;
                            break;
                        }
                    }

                    if (!found) {
                        System.out.println("Student not found.");
                    }

                    break;

                case 4:

                    int updateId = getInt(
                            scan,
                            "Enter Student ID to update: ");

                    boolean updated = false;

                    for (Student s : students) {

                        if (s.id == updateId) {

                            System.out.println("\nEnter new student details:");

                            s.name = getName(
                                    scan,
                                    "Enter New Name: ");

                            s.age = getAge(scan);

                            s.course = getCourse(
                                    scan,
                                    "Enter New Course: ");

                            s.marks = getMarks(scan);

                            System.out.println(
                                    "Student updated successfully!");

                            updated = true;

                            break;
                        }
                    }

                    if (!updated) {
                        System.out.println("Student not found.");
                    }

                    break;

                case 5:

                    int deleteId = getInt(
                            scan,
                            "Enter Student ID to delete: ");

                    boolean deleted = false;

                    for (int i = 0; i < students.size(); i++) {

                        if (students.get(i).id == deleteId) {

                            students.remove(i);

                            System.out.println("Student deleted successfully!");

                            deleted = true;
                            break;
                        }
                    }

                    if (!deleted) {
                        System.out.println("Student not found.");
                    }

                    break;

                case 6:

                    System.out.println("Thank you for using Student Management System!");

                    break;

                default:

                    System.out.println("Invalid choice! Please try again.");
            }

        } while (choice != 6);

        scan.close();
    }
}