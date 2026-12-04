package OOPS;


import java.util.Scanner;

class Student {
    int rollno;
    String name;
}

class Marks extends Student {
    int Java_theory;
    int Java_practical;
    int total;

    void setMark(Scanner sc) {
        System.out.print("Enter Roll Number: ");
        rollno = sc.nextInt();
        sc.nextLine();

        System.out.print("Enter Student Name: ");
        name = sc.nextLine();

        System.out.print("Enter Java Theory Marks: ");
        Java_theory = sc.nextInt();

        System.out.print("Enter Java Practical Marks: ");
        Java_practical = sc.nextInt();

        total = Java_theory + Java_practical;
    }

    void display() {
        System.out.println("\n--- Student Details ---");
        System.out.println("Roll Number: " + rollno);
        System.out.println("Name: " + name);
        System.out.println("Java Theory Marks: " + Java_theory);
        System.out.println("Java Practical Marks: " + Java_practical);
        System.out.println("Total Java Marks: " + total);
    }
}

public class FinalMarks10 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        Marks obj = new Marks();

        obj.setMark(sc);
        obj.display();

        sc.close();
    }
}
