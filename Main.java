import java.util.Scanner;

public class Main {
    static Scanner scanner       = new Scanner(System.in);
    static School  school        = new School("Java High School");
    static int     studentCounter = 1001;
    static int     subjects       = 5;   // marks entered per student

    public static void main(String[] args) {
        // Pre-load sample students
        school.addStudent(new Student(studentCounter++, "Lalith Krishna", new int[]{92, 88, 95, 90, 85}));
        school.addStudent(new Student(studentCounter++, "Arjun Kumar",    new int[]{75, 70, 68, 72, 65}));
        school.addStudent(new Student(studentCounter++, "Priya Sharma",   new int[]{45, 50, 40, 55, 48}));
        school.addStudent(new Student(studentCounter++, "Ravi Teja",      new int[]{85, 90, 88, 92, 87}));

        int choice;
        do {
            printMenu();
            System.out.print("Enter choice: ");
            choice = scanner.nextInt();
            scanner.nextLine();

            switch (choice) {
                case 1 -> addStudent();
                case 2 -> school.displayAll();
                case 3 -> searchStudent();
                case 4 -> removeStudent();
                case 5 -> school.displayTopStudents(80);
                case 6 -> school.displaySortedByAverage();
                case 7 -> updateMarks();
                case 0 -> System.out.println("👋 Goodbye!");
                default -> System.out.println("❌ Invalid option.");
            }
        } while (choice != 0);
    }

    static void printMenu() {
        System.out.println("\n===== Student Management System =====");
        System.out.println("1. Add Student");
        System.out.println("2. View All Students");
        System.out.println("3. Search Student by ID");
        System.out.println("4. Remove Student");
        System.out.println("5. Display Top Students (avg >= 80)");
        System.out.println("6. Rank Students by Average");
        System.out.println("7. Update Student Marks");
        System.out.println("0. Exit");
        System.out.println("=====================================");
    }

    static void addStudent() {
        System.out.print("Enter student name: ");
        String name = scanner.nextLine();
        int[] marks = new int[subjects];
        System.out.println("Enter marks for " + subjects + " subjects (0–100):");
        for (int i = 0; i < subjects; i++) {
            System.out.print("  Subject " + (i + 1) + ": ");
            try {
                marks[i] = scanner.nextInt();
            } catch (Exception e) {
                System.out.println("❌ Invalid input.");
                scanner.nextLine();
                return;
            }
        }
        scanner.nextLine();
        try {
            school.addStudent(new Student(studentCounter++, name, marks));
        } catch (IllegalArgumentException e) {
            System.out.println("❌ " + e.getMessage());
            studentCounter--;
        }
    }

    static void searchStudent() {
        System.out.print("Enter Student ID: ");
        int id = scanner.nextInt(); scanner.nextLine();
        Student s = school.searchById(id);
        if (s == null) System.out.println("❌ Student not found: ID " + id);
        else s.displayDetails();
    }

    static void removeStudent() {
        System.out.print("Enter Student ID to remove: ");
        int id = scanner.nextInt(); scanner.nextLine();
        school.removeStudent(id);
    }

    static void updateMarks() {
        System.out.print("Enter Student ID: ");
        int id = scanner.nextInt(); scanner.nextLine();
        Student s = school.searchById(id);
        if (s == null) { System.out.println("❌ Student not found."); return; }
        int[] marks = new int[subjects];
        System.out.println("Enter new marks for " + subjects + " subjects:");
        for (int i = 0; i < subjects; i++) {
            System.out.print("  Subject " + (i + 1) + ": ");
            marks[i] = scanner.nextInt();
        }
        scanner.nextLine();
        try {
            s.setMarks(marks);
            System.out.printf("✅ Marks updated! New Average: %.2f | Grade: %s%n",
                s.getAverage(), s.getGrade());
        } catch (IllegalArgumentException e) {
            System.out.println("❌ " + e.getMessage());
        }
    }
}