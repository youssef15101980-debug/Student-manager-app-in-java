import java.util.*;
public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        ArrayList<Student> myStudent = new ArrayList<>();
        ArrayList<Course> courseCatalog = new ArrayList<>();
        courseCatalog.add(new Course("database", "IS211", 3));
        courseCatalog.add(new Course("Software engineering","CS251",3));
        courseCatalog.add(new Course("Management","DS251",2));



        System.out.println("Welcome to the Student manager:");

        while (true) {
            System.out.println("1. Add student");
            System.out.println("2. view students");
            System.out.println("3. Register course");

            int choice = scanner.nextInt();
            scanner.nextLine();
            if (choice == 1) {
                System.out.println("What is the student name?");
                String name = scanner.nextLine();

                System.out.println("What is the student id?");
                int id = scanner.nextInt();
                System.out.println("What is the student gpa?");
                double gpa = scanner.nextDouble();
                scanner.nextLine();

                Student s = new Student(name, id, gpa);
                myStudent.add(s);
                System.out.println("Student added successfully! ");

            } else if (choice == 2) {
                System.out.println("---Student list---");
                for (Student s : myStudent) {
                    System.out.println(s);
                }
            } else if (choice == 3) {
                System.out.println("---Available courses---");
                for (int i = 0; i < courseCatalog.size(); i++) {
                    System.out.println((i + 1) + ". " + courseCatalog.get(i));
                }
                System.out.println("Enter the number of the course to register: ");
                int choice1 = scanner.nextInt();

                if (choice1 > 0 && choice1 <= courseCatalog.size()) {
                    Course selectedCourse = courseCatalog.get(choice1 - 1);
                    System.out.println("Enter the ID of the student to enroll:");
                    int studentId = scanner.nextInt();
                    scanner.nextLine();
                    Student foundStudent = null;

                    for (Student s : myStudent) {
                        if (s.id == studentId) {
                            foundStudent = s;
                            break;
                        }
                    }
                            if (foundStudent != null) {
                                foundStudent.enroll(selectedCourse);
                            }
                            else {
                                System.out.println("Error: Student with ID " + studentId + " not found.");
                            }




                }
            }
        }
    }
}
