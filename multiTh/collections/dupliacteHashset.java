package collections;

import java.util.*;

public class dupliacteHashset {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        HashSet<String> students = new HashSet<>();

        System.out.println("Enter number of students:");
        int n = sc.nextInt();

        for (int i = 0; i < n; i++) {

            System.out.println("Enter student name:");
            String name = sc.next();

            if (students.add(name)) {
                System.out.println("Student added.");
            } else {
                System.out.println("Duplicate name! Not added.");
            }
        }

        System.out.println("Student Names: " + students);

        sc.close();
    }
}
