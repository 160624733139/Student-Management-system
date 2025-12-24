import java.util.*;

class Student {
    private String name;
    private int age;
    private int id;
    private String course;
    private double marks;

    public Student(int id, String name, int age, String course, double marks) {
        this.id = id;
        this.name = name;
        this.age = age;
        this.course = course;
        this.marks = marks;
    }

    public int getId() { return id; }
    public void setName(String name) { this.name = name; }
    public void setAge(int age) { this.age = age; }
    public void setCourse(String course) { this.course = course; }
    public void setMarks(double marks) { this.marks = marks; }

    @Override
    public String toString() {
        return String.format("ID: %d | Name: %s | Age: %d | Course: %s | Marks: %.2f",
                id, name, age, course, marks);
    }
}

public class studentmanagement {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        ArrayList<Student> students = new ArrayList<>();

        while (true) {
            System.out.println("\n--- Student Management System ---");
            System.out.println("1. Add student details");
            System.out.println("2. View students details");
            System.out.println("3. Update student details");
            System.out.println("4. Delete student details");
            System.out.println("5. Exit");
            System.out.print("Enter your choice: ");
            int choice = sc.nextInt();
            sc.nextLine(); // consume newline

            switch (choice) {
                case 1: // Add student
                    System.out.print("Enter Student ID: ");
                    int id = sc.nextInt();
                    sc.nextLine();

                    System.out.print("Enter Student Name: ");
                    String name = sc.nextLine();

                    System.out.print("Enter Student Age: ");
                    int age = sc.nextInt();
                    sc.nextLine();

                    System.out.print("Enter Student Course: ");
                    String course = sc.nextLine();

                    System.out.print("Enter Student Marks: ");
                    double marks = sc.nextDouble();

                    students.add(new Student(id, name, age, course, marks));
                    System.out.println("Student added successfully!");
                    break;

                case 2: // View students
                    if (students.isEmpty()) {
                        System.out.println("No students available.");
                    } else {
                        System.out.println("\n--- Student List ---");
                        for (Student s : students) {
                            System.out.println(s);
                        }
                    }
                    break;

                case 3: // Update student
                    System.out.print("Enter Student ID to update: ");
                    int updateId = sc.nextInt();
                    sc.nextLine();

                    boolean foundUpdate = false;
                    for (Student s : students) {
                        if (s.getId() == updateId) {
                            foundUpdate = true;
                            System.out.print("Enter new name: ");
                            s.setName(sc.nextLine());

                            System.out.print("Enter new age: ");
                            s.setAge(sc.nextInt());
                            sc.nextLine();

                            System.out.print("Enter new course: ");
                            s.setCourse(sc.nextLine());

                            System.out.print("Enter new marks: ");
                            s.setMarks(sc.nextDouble());

                            System.out.println("Student updated successfully!");
                            break;
                        }
                    }
                    if (!foundUpdate) {
                        System.out.println("Student with ID " + updateId + " not found.");
                    }
                    break;

                case 4: // Delete student
                    System.out.print("Enter Student ID to delete: ");
                    int deleteId = sc.nextInt();
                    sc.nextLine();

                    boolean removed = false;
                    Iterator<Student> iterator = students.iterator();
                    while (iterator.hasNext()) {
                        Student s = iterator.next();
                        if (s.getId() == deleteId) {
                            iterator.remove();
                            removed = true;
                            System.out.println("Student deleted successfully!");
                            break;
                        }
                    }
                    if (!removed) {
                        System.out.println("Student with ID " + deleteId + " not found.");
                    }
                    break;

                case 5: // Exit
                    System.out.println("YOU ARE EXITING STUDENT CONSOLE..");
                    sc.close();
                    return;

                default:
                    System.out.println("Invalid choice! Please try again.");
            }
        }
    }
}
