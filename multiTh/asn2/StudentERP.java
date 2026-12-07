package asn2;


import java.util.Scanner;

class StudentInfo {

    int StudPRN;
    String StudName;
    String StudGender;
    String StudContactNumber;

    StudentInfo(int prn, String name, String gender, String contact) {
        StudPRN = prn;
        StudName = name;
        StudGender = gender;
        StudContactNumber = contact;
    }

    void display() {
        System.out.println("Student PRN: " + StudPRN);
        System.out.println("Student Name: " + StudName);
        System.out.println("Student Gender: " + StudGender);
        System.out.println("Contact Number: " + StudContactNumber);
    }
}

public class StudentERP {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.println("Enter Student PRN:");
        int prn = sc.nextInt();

        System.out.println("Enter Student Name:");
        String name = sc.next();

        System.out.println("Enter Student Gender:");
        String gender = sc.next();

        System.out.println("Enter Contact Number:");
        String contact = sc.next();

        StudentInfo s1 = new StudentInfo(prn, name, gender, contact);

        System.out.println("\nStudent Information:");
        s1.display();

        sc.close();
    }
}

