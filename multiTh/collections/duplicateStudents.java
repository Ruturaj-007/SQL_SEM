package collections;

import java.util.ArrayList;
import java.util.Scanner;

public class duplicateStudents {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        ArrayList<String> Students = new ArrayList<>();

        System.out.println("Enter no of students");
        int n = sc.nextInt();

        for (int i = 0; i < n; i++) {
            System.out.println("Enter name of student: ");
            String student = sc.next();

            if (Students.contains(student)) {
                System.out.println("Duplicate student found!!");
            } else {
                Students.add(student);
                System.out.println("Student added!!");
            }
        }
        System.out.println("Students : " + Students);
        sc.close();
    }
}
