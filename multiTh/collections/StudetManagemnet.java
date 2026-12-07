package collections;


import java.util.*;

class Student {
    int rollNo;
    String name;
    double percentage;

    Student(int rollNo, String name, double percentage) {
        this.rollNo = rollNo;
        this.name = name;
        this.percentage = percentage;
    }

    void display() {
        System.out.println(rollNo + "  " + name + "  " + percentage);
    }
}

public class StudetManagemnet {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        ArrayList<Student> students = new ArrayList<>();

        int choice;

        do {
            System.out.println("\n===== STUDENT MANAGEMENT SYSTEM =====");
            System.out.println("1. Add Student");
            System.out.println("2. Display All Students");
            System.out.println("3. Search Student by Roll Number");
            System.out.println("4. Delete Student");
            System.out.println("5. Display Total Students");
            System.out.println("6. Exit");

            System.out.println("Enter your choice:");
            choice = sc.nextInt();

            switch (choice) {

                case 1:
                    System.out.println("Enter number of students:");
                    int n = sc.nextInt();

                    for (int i = 0; i < n; i++) {
                        System.out.println("Enter Roll Number:");
                        int roll = sc.nextInt();

                        System.out.println("Enter Name:");
                        String name = sc.next();

                        System.out.println("Enter Percentage:");
                        double per = sc.nextDouble();

                        students.add(new Student(roll, name, per));
                    }
                    break;

                case 2:
                    System.out.println("Roll No  Name  Percentage");
                    for (Student s : students) {
                        s.display();
                    }
                    break;

                case 3:
                    System.out.println("Enter Roll Number to search:");
                    int searchRoll = sc.nextInt();

                    boolean found = false;

                    for (Student s : students) {
                        if (s.rollNo == searchRoll) {
                            s.display();
                            found = true;
                            break;
                        }
                    }

                    if (!found) {
                        System.out.println("Student not found.");
                    }
                    break;

                case 4:
                    System.out.println("Enter Roll Number to delete:");
                    int deleteRoll = sc.nextInt();

                    boolean deleted = false;

                    for (int i = 0; i < students.size(); i++) {
                        if (students.get(i).rollNo == deleteRoll) {
                            students.remove(i);
                            deleted = true;
                            System.out.println("Student deleted.");
                            break;
                        }
                    }

                    if (!deleted) {
                        System.out.println("Student not found.");
                    }
                    break;

                case 5:
                    System.out.println("Total Students: " + students.size());
                    break;

                case 6:
                    System.out.println("Exiting program.");
                    break;

                default:
                    System.out.println("Invalid choice.");
            }

        } while (choice != 6);

        sc.close();
    }
}

