
package OOPS;

import java.util.Scanner;

class Student {
    int rollno;
    String name;
}

class Marks extends Student {
    int javaTheory;
    int javaPractical;
    int total;

    void setMark(Scanner sc) {
        System.out.print("Enter Roll Number: ");
        rollno = sc.nextInt();
        sc.nextLine();

        System.out.print("Enter Student Name: ");
        name = sc.nextLine();

        System.out.print("Enter Java Theory Marks: ");
        javaTheory = sc.nextInt();

        System.out.print("Enter Java Practical Marks: ");
        javaPractical = sc.nextInt();

        total = javaTheory + javaPractical;
    }

    void display() {
        System.out.println("\n--- Student Details ---");
        System.out.println("Roll Number: " + rollno);
        System.out.println("Name: " + name);
        System.out.println("Java Theory Marks: " + javaTheory);
        System.out.println("Java Practical Marks: " + javaPractical);
        System.out.println("Total Java Marks: " + total);
    }
}

public class FinalMarks_8 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        Marks obj = new Marks();

        obj.setMark(sc);
        obj.display();

        sc.close();
    }
}
