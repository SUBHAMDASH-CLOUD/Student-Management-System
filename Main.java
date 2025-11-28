import java.util.*;

class Student {
    private int id;
    private String name;
    private double marks;

    public Student(int id, String name, double marks) {
        this.id = id;
        this.name = name;
        this.marks = marks;
    }

    public int getId() { return id; }
    public String getName() { return name; }
    public double getMarks() { return marks; }

    public void setMarks(double marks) { this.marks = marks; }

    @Override
    public String toString() {
        return "ID: " + id + ", Name: " + name + ", Marks: " + marks;
    }
}

class StudentManager {
    private ArrayList<Student> students = new ArrayList<>();

    public void addStudent(Student s) {
        students.add(s);
        System.out.println("Student added successfully!\n");
    }

    public void viewStudents() {
        if (students.isEmpty()) {
            System.out.println("No students found.\n");
            return;
        }
        System.out.println("--- Student List ---");
        for (Student s : students) {
            System.out.println(s);
        }
        System.out.println();
    }

    public void updateMarks(int id, double newMarks) {
        for (Student s : students) {
            if (s.getId() == id) {
                s.setMarks(newMarks);
                System.out.println("Marks updated successfully!\n");
                return;
            }
        }
        System.out.println("Student not found!\n");
    }

    public void deleteStudent(int id) {
        Iterator<Student> it = students.iterator();
        while (it.hasNext()) {
            Student s = it.next();
            if (s.getId() == id) {
                it.remove();
                System.out.println("Student deleted successfully!\n");
                return;
            }
        }
        System.out.println("Student not found!\n");
    }
}

public class Main {
    private static int getInt(Scanner sc, String message) {
        while (true) {
            System.out.print(message);
            try {
                return Integer.parseInt(sc.nextLine());
            } catch (Exception e) {
                System.out.println("Invalid input! Please enter a number.");
            }
        }
    }

    private static double getDouble(Scanner sc, String message) {
        while (true) {
            System.out.print(message);
            try {
                return Double.parseDouble(sc.nextLine());
            } catch (Exception e) {
                System.out.println("Invalid input! Please enter a number.");
            }
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        StudentManager sm = new StudentManager();

        while (true) {
            System.out.println("===== Student Management System =====");
            System.out.println("1. Add Student");
            System.out.println("2. View Students");
            System.out.println("3. Update Marks");
            System.out.println("4. Delete Student");
            System.out.println("5. Exit");

            int choice = getInt(sc, "Enter choice: ");

            switch (choice) {
                case 1:
                    int id = getInt(sc, "Enter ID: ");
                    System.out.print("Enter Name: ");
                    String name = sc.nextLine();
                    double marks = getDouble(sc, "Enter Marks: ");
                    sm.addStudent(new Student(id, name, marks));
                    break;

                case 2:
                    sm.viewStudents();
                    break;

                case 3:
                    int uid = getInt(sc, "Enter Student ID to update: ");
                    double newMarks = getDouble(sc, "Enter new Marks: ");
                    sm.updateMarks(uid, newMarks);
                    break;

                case 4:
                    int did = getInt(sc, "Enter Student ID to delete: ");
                    sm.deleteStudent(did);
                    break;

                case 5:
                    System.out.println("Exiting... Goodbye!");
                    return;

                default:
                    System.out.println("Invalid choice! Try again.\n");
            }
        }
    }
}
