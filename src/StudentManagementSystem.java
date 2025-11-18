import java.util.ArrayList;
import java.util.Scanner;

interface DataBaseOperations {
    boolean addStudent(Student student);
    boolean updateStudent(Student student);
    boolean deleteStudent(Student student);
    void viewStudents();
}

class Person {
    private int sid;
    private String name;

    public Person(int sid, String name) {
        this.sid = sid;
        this.name = name;
    }

    public int getSid() {
        return sid;
    }
    public void setSid(int sid) {
        this.sid = sid;

    }

    public String getName() {
        return name;
    }
    public void setName(String name) {
        this.name = name;
    }
}

class Student extends Person implements DataBaseOperations {
    private String course;
    private int marks;

    static ArrayList<Student> students = new ArrayList<>();

    public Student(int sid, String name, String course, int marks) {
        super(sid, name);
        this.course = course;
        this.marks = marks;
    }

    public String getCourse() {
        return course;
    }
    public void setCourse(String course) {
        this.course = course;
    }

    public int getMarks() {
        return marks;
    }
    public void setMarks(int marks) {
        this.marks = marks;
    }

    @Override
    public boolean addStudent(Student student) {
        students.add(student);
        return true;
    }

    @Override
    public boolean updateStudent(Student student) {
        for (Student s : students) {
            if (s.getSid() == student.getSid()) {
                s.setName(student.getName());
                s.setCourse(student.getCourse());
                s.setMarks(student.getMarks());
                return true;
            }
        }
        return false;
    }

    @Override
    public boolean deleteStudent(Student student) {
        return students.removeIf(s -> s.getSid() == student.getSid());
    }

    @Override
    public void viewStudents() {
        if (students.isEmpty()) {
            System.out.println("No Students Found");
            return;
        }

        for (Student s : students) {
            System.out.println("ID: " + s.getSid());
            System.out.println("Name: " + s.getName());
            System.out.println("Course: " + s.getCourse());
            System.out.println("Marks: " + s.getMarks());
        }
    }
}

class Teacher extends Person {
    Teacher(int id, String name) {
        super(id, name);
    }
}

public class StudentManagementSystem {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        Student operations = new Student(0, "", "", 0);

        while (true) {
            System.out.println("\n1. Add Student");
            System.out.println("2. Update Student");
            System.out.println("3. Delete Student");
            System.out.println("4. View All Students");
            System.out.println("5. Exit");
            System.out.print("Enter choice: ");

            int choice = scanner.nextInt();
            scanner.nextLine();

            if (choice == 5) break;

            switch (choice) {

                case 1:
                    System.out.print("Enter ID: ");
                    int id = scanner.nextInt();
                    scanner.nextLine();
                    System.out.print("Enter Name: ");
                    String name = scanner.nextLine();
                    System.out.print("Enter Course: ");
                    String course = scanner.nextLine();
                    System.out.print("Enter Marks: ");
                    int marks = scanner.nextInt();

                    Student newStudent = new Student(id, name, course, marks);
                    operations.addStudent(newStudent);
                    System.out.println("Student Added");
                    break;

                case 2:
                    System.out.print("Enter ID to Update: ");
                    int id2 = scanner.nextInt();
                    scanner.nextLine();
                    System.out.print("Enter New Name: ");
                    String newName = scanner.nextLine();
                    System.out.print("Enter New Course: ");
                    String newCourse = scanner.nextLine();
                    System.out.print("Enter New Marks: ");
                    int newMarks = scanner.nextInt();

                    Student updatedStudent = new Student(id2, newName, newCourse, newMarks);
                    if (operations.updateStudent(updatedStudent))
                        System.out.println("Student Updated");
                    else
                        System.out.println("Student Not Found");
                    break;

                case 3:
                    System.out.print("Enter ID to Delete: ");
                    int id3 = scanner.nextInt();

                    Student deleteStudent = new Student(id3, "", "", 0);
                    if (operations.deleteStudent(deleteStudent))
                        System.out.println("Student Deleted");
                    else
                        System.out.println("Student Not Found");
                    break;

                case 4:
                    operations.viewStudents();
                    break;

                default:
                    System.out.println("Invalid Choice");
            }
        }
    }
}
