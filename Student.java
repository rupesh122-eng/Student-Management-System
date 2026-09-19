public class Student {

    // Student information
    int id;
    String name;
    int age;
    String course;
    double marks;

    // Constructor to initialize student details
    Student(int id, String name, int age, String course, double marks) {
        this.id = id;
        this.name = name;
        this.age = age;
        this.course = course;
        this.marks = marks;
    }

    // Displays complete student information
    void displayStudent() {
        System.out.println("\n======================================");
        System.out.println("       STUDENT MANAGEMENT SYSTEM");
        System.out.println("======================================");
        System.out.println("1. Add Student");
        System.out.println("2. View Students");
        System.out.println("3. Search Student");
        System.out.println("4. Update Student");
        System.out.println("5. Delete Student");
        System.out.println("6. Exit");
        System.out.println("======================================");
    }

    // Displays student information in table format
    void displayTableRow() {

        System.out.printf(
                "%-8d %-20s %-6d %-25s %-8.2f%n",
                id,
                name,
                age,
                course,
                marks);
    }

}