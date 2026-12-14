
import java.util.ArrayList;
import java.util.Scanner;

class Student {
    int id;
    String name;
    double marks;

    Student(int id, String name, double marks) {
        this.id = id;
        this.name = name;
        this.marks = marks;
    }

    void display() {
        System.out.println("ID: " + id +
                " | Name: " + name +
                " | Marks: " + marks);
    }
}

public class Main {

    static ArrayList<Student> students = new ArrayList<>();
    static Scanner sc = new Scanner(System.in);

    public static void main(String[] args) {

        while (true) {
            System.out.println("\n===== STUDENT MANAGEMENT SYSTEM =====");
            System.out.println("1. Add Student");
            System.out.println("2. View All Students");
            System.out.println("3. Search Student");
            System.out.println("4. Update Student");
            System.out.println("5. Delete Student");
            System.out.println("6. Calculate Average Marks");
            System.out.println("7. Exit");

            try {
                System.out.print("Enter your choice: ");
                int choice = Integer.parseInt(sc.nextLine());

                switch (choice) {
                    case 1:
                        addStudent();
                        break;
                    case 2:
                        viewStudents();
                        break;
                    case 3:
                        searchStudent();
                        break;
                    case 4:
                        updateStudent();
                        break;
                    case 5:
                        deleteStudent();
                        break;
                    case 6:
                        calculateAverage();
                        break;
                    case 7:
                        System.out.println("Thank you!");
                        return;
                    default:
                        System.out.println("Invalid choice!");
                }

            } catch (NumberFormatException e) {
                System.out.println("Please enter a valid number.");
            }
        }
    }

    static void addStudent() {
        try {
            System.out.print("Enter Student ID: ");
            int id = Integer.parseInt(sc.nextLine());

            if (findStudent(id) != null) {
                System.out.println("Student ID already exists!");
                return;
            }

            System.out.print("Enter Name: ");
            String name = sc.nextLine();

            System.out.print("Enter Marks: ");
            double marks = Double.parseDouble(sc.nextLine());

            if (marks < 0 || marks > 100) {
                System.out.println("Marks must be between 0 and 100.");
                return;
            }

            students.add(new Student(id, name, marks));
            System.out.println("Student added successfully!");

        } catch (NumberFormatException e) {
            System.out.println("Invalid input!");
        }
    }

    static void viewStudents() {
        if (students.isEmpty()) {
            System.out.println("No student records found.");
            return;
        }

        for (Student s : students) {
            s.display();
        }
    }

    static void searchStudent() {
        System.out.print("Enter Student ID: ");
        try {
            int id = Integer.parseInt(sc.nextLine());
            Student s = findStudent(id);

            if (s != null) {
                s.display();
            } else {
                System.out.println("Student not found!");
            }
        } catch (NumberFormatException e) {
            System.out.println("Invalid ID!");
        }
    }

    static void updateStudent() {
        System.out.print("Enter Student ID: ");

        try {
            int id = Integer.parseInt(sc.nextLine());
            Student s = findStudent(id);

            if (s == null) {
                System.out.println("Student not found!");
                return;
            }

            System.out.print("Enter New Name: ");
            String name = sc.nextLine();

            System.out.print("Enter New Marks: ");
            double marks = Double.parseDouble(sc.nextLine());

            if (marks < 0 || marks > 100) {
                System.out.println("Invalid marks!");
                return;
            }

            s.name = name;
            s.marks = marks;

            System.out.println("Student updated successfully!");

        } catch (NumberFormatException e) {
            System.out.println("Invalid input!");
        }
    }

    static void deleteStudent() {
        System.out.print("Enter Student ID: ");

        try {
            int id = Integer.parseInt(sc.nextLine());
            Student s = findStudent(id);

            if (s != null) {
                students.remove(s);
                System.out.println("Student deleted successfully!");
            } else {
                System.out.println("Student not found!");
            }
        } catch (NumberFormatException e) {
            System.out.println("Invalid ID!");
        }
    }

    static void calculateAverage() {
        if (students.isEmpty()) {
            System.out.println("No records available.");
            return;
        }

        double total = 0;

        for (Student s : students) {
            total += s.marks;
        }

        System.out.println("Average Marks: " +
                (total / students.size()));
    }

    static Student findStudent(int id) {
        for (Student s : students) {
            if (s.id == id) {
                return s;
            }
        }
        return null;
    }
}
