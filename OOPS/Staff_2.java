package OOPS;

class Staff {
    String name;
    String birth_date;
    String designation;
    double salary;

     // Constructor
    Staff(String n, String bd, String des, double sal) {
        name = n;
        birth_date = bd;
        designation = des;
        salary = sal;
    }

     // Display method
    void display() {
        System.out.println("Name: " + name);
        System.out.println("Birth Date: " + birth_date);
        System.out.println("Designation: " + designation);
        System.out.println("Salary: " + salary);
        System.out.println("----------------------");
    }
}


public class Staff_2 {
    public static void main(String[] args) {
        // Creating five objects
        Staff s1 = new Staff("Rahul", "12-05-1998", "Manager", 50000);
        Staff s2 = new Staff("Amit", "15-08-1999", "Developer", 40000);
        Staff s3 = new Staff("Priya", "20-03-1997", "HR", 60000);
        Staff s4 = new Staff("Sneha", "10-11-1996", "Tester", 35000);
        Staff s5 = new Staff("Rohan", "25-01-1995", "Director", 80000);

        // Display staff details
        s1.display();
        s2.display();
        s3.display();
        s4.display();
        s5.display();

        Staff[] staff = {s1,s2,s3,s4,s5};
        Staff highest = staff[0];

        for (int i = 1; i < staff.length; i++) {
            if (staff[i].salary > highest.salary) {
                highest = staff[i];
            }
        }

        System.out.println("Highest salary staff: " + highest.name);
        System.out.println("Highest salary: " + highest.salary);
    }
}
