import java.util.ArrayList;
import java.util.Iterator;
import java.util.Scanner;

// ================= ABSTRACT CLASS =================
abstract class Person {
    protected String name;
    protected String email;

    public Person(String name, String email) {
        this.name = name;
        this.email = email;
    }

    // Abstract method
    public abstract void display();
}

// ================= STUDENT CLASS =================
class Student extends Person {
    private int rollNo;
    private String course;
    private double marks;
    private String grade;

    public Student(String name, String email, int rollNo, String course, double marks) {
        super(name, email);
        this.rollNo = rollNo;
        this.course = course;
        this.marks = marks;
        this.grade = calculateGrade(marks);
    }

    // Grade calculation
    public String calculateGrade(double marks) {
        if (marks >= 90) return "A";
        else if (marks >= 75) return "B";
        else if (marks >= 60) return "C";
        else if (marks >= 50) return "D";
        else return "F";
    }

    // Method Overriding
    @Override
    public void display() {
        System.out.println("\n--- Student Details ---");
        System.out.println("Name: " + name);
        System.out.println("Email: " + email);
        System.out.println("Roll No: " + rollNo);
        System.out.println("Course: " + course);
        System.out.println("Marks: " + marks);
        System.out.println("Grade: " + grade);
    }

    // Getters & setters
    public int getRollNo() { return rollNo; }
    public double getMarks() { return marks; }
    public String getCourse() { return course; }
    public String getEmail() { return email; }

    public void setMarks(double marks) {
        this.marks = marks;
        this.grade = calculateGrade(marks);
    }
    public void setCourse(String course) { this.course = course; }
    public void setEmail(String email) { this.email = email; }
}

// ================= INTERFACE =================
interface RecordActions {
    void add(Student s);
    void delete(int rollNo);
    void update(int rollNo); // this will use the scanner owned by manager in this design
    void view();
}

// ================= MANAGER CLASS =================
class StudentManager implements RecordActions {
    private ArrayList<Student> students = new ArrayList<>();
    private final Scanner sc;

    // Accept the Scanner from main to avoid multiple scanners
    public StudentManager(Scanner sc) {
        this.sc = sc;
    }

    // Add Student
    @Override
    public void add(Student s) {
        for (Student st : students) {
            if (st.getRollNo() == s.getRollNo()) {
                System.out.println("❌ Roll number already exists!");
                return;
            }
        }
        students.add(s);
        System.out.println("✔ Student added successfully!");
    }

    // Delete Student - safe removal with iterator
    @Override
    public void delete(int rollNo) {
        Iterator<Student> it = students.iterator();
        while (it.hasNext()) {
            Student st = it.next();
            if (st.getRollNo() == rollNo) {
                it.remove();
                System.out.println("✔ Student deleted successfully!");
                return;
            }
        }
        System.out.println("❌ Roll number not found!");
    }

    // Update Student - reads input via the provided scanner
    @Override
    public void update(int rollNo) {
        for (Student st : students) {
            if (st.getRollNo() == rollNo) {
                System.out.println("\nWhat do you want to update?");
                System.out.println("1. Marks");
                System.out.println("2. Course");
                System.out.println("3. Email");
                System.out.print("Choose: ");
                int ch = -1;
                if (sc.hasNextInt()) {
                    ch = sc.nextInt();
                    sc.nextLine(); // consume newline
                } else {
                    sc.nextLine(); // consume bad token
                }

                switch (ch) {
                    case 1:
                        System.out.print("Enter new marks: ");
                        while (!sc.hasNextDouble()) {
                            System.out.print("Please enter a valid number for marks: ");
                            sc.next();
                        }
                        double newMarks = sc.nextDouble();
                        sc.nextLine(); // consume newline
                        st.setMarks(newMarks);
                        break;
                    case 2:
                        System.out.print("Enter new course: ");
                        String newCourse = sc.nextLine(); // allow multi-word course
                        st.setCourse(newCourse);
                        break;
                    case 3:
                        System.out.print("Enter new email: ");
                        String newEmail = sc.nextLine();
                        st.setEmail(newEmail);
                        break;
                    default:
                        System.out.println("Invalid choice!");
                        return;
                }

                System.out.println("✔ Student updated successfully!");
                return;
            }
        }
        System.out.println("❌ Roll number not found!");
    }

    // View Students
    @Override
    public void view() {
        if (students.isEmpty()) {
            System.out.println("No student records available.");
            return;
        }

        System.out.println("\n===== Student Records =====");
        for (Student s : students) {
            s.display();
        }
    }
}

// ================= MAIN CLASS =================
public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        StudentManager sm = new StudentManager(sc);

        while (true) {
            System.out.println("\n===== Student Management System =====");
            System.out.println("1. Add Student");
            System.out.println("2. Delete Student");
            System.out.println("3. Update Student");
            System.out.println("4. View All Students");
            System.out.println("5. Exit");
            System.out.print("Enter your choice: ");

            int choice = -1;
            if (sc.hasNextInt()) {
                choice = sc.nextInt();
                sc.nextLine(); // consume newline
            } else {
                System.out.println("Please enter a valid number.");
                sc.nextLine(); // discard
                continue;
            }

            switch (choice) {
                case 1:
                    System.out.print("Enter Name: ");
                    String name = sc.nextLine(); // allow spaces in name
                    System.out.print("Enter Email: ");
                    String email = sc.nextLine();
                    System.out.print("Enter Roll No: ");
                    while (!sc.hasNextInt()) {
                        System.out.print("Please enter a valid integer for roll no: ");
                        sc.next();
                    }
                    int roll = sc.nextInt();
                    sc.nextLine(); // consume newline
                    System.out.print("Enter Course: ");
                    String course = sc.nextLine();
                    System.out.print("Enter Marks: ");
                    while (!sc.hasNextDouble()) {
                        System.out.print("Please enter a valid number for marks: ");
                        sc.next();
                    }
                    double marks = sc.nextDouble();
                    sc.nextLine(); // consume newline

                    Student s = new Student(name, email, roll, course, marks);
                    sm.add(s);
                    break;

                case 2:
                    System.out.print("Enter Roll No to delete: ");
                    while (!sc.hasNextInt()) {
                        System.out.print("Please enter a valid roll number: ");
                        sc.next();
                    }
                    sm.delete(sc.nextInt());
                    sc.nextLine(); // consume newline
                    break;

                case 3:
                    System.out.print("Enter Roll No to update: ");
                    while (!sc.hasNextInt()) {
                        System.out.print("Please enter a valid roll number: ");
                        sc.next();
                    }
                    sm.update(sc.nextInt());
                    sc.nextLine(); // consume newline (update consumes some input too)
                    break;

                case 4:
                    sm.view();
                    break;

                case 5:
                    System.out.println("Exiting...");
                    sc.close();
                    return;

                default:
                    System.out.println("Invalid choice! Please try again.");
            }
        }
    }
}