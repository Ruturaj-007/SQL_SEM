package collections;


import java.util.*;

class Employee {
    int id;
    String name;
    String department;
    int salary;

    Employee(int id, String name, String department, int salary) {
        this.id = id;
        this.name = name;
        this.department = department;
        this.salary = salary;
    }

    void display() {
        System.out.println("ID: " + id);
        System.out.println("Name: " + name);
        System.out.println("Department: " + department);
        System.out.println("Salary: " + salary);
        System.out.println("--------------------");
    }
}

public class EmployeeManagement {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        ArrayList<Employee> emplist = new ArrayList<>();

        int choice;

        do {
            System.out.println("\n===== EMPLOYEE MANAGEMENT SYSTEM =====");
            System.out.println("1. Add Employee");
            System.out.println("2. Display All Employees");
            System.out.println("3. Search Employee by ID");
            System.out.println("4. Update Employee Details");
            System.out.println("5. Delete Employee");
            System.out.println("6. Display Total Employees");
            System.out.println("7. Exit");

            System.out.println("Enter your choice:");
            choice = sc.nextInt();

            switch (choice) {

                case 1:
                    System.out.println("Enter number of employees:");
                    int n = sc.nextInt();

                    for (int i = 0; i < n; i++) {
                        System.out.println("Enter ID:");
                        int id = sc.nextInt();

                        System.out.println("Enter Name:");
                        String name = sc.next();

                        System.out.println("Enter Department:");
                        String dept = sc.next();

                        System.out.println("Enter Salary:");
                        int salary = sc.nextInt();

                        emplist.add(new Employee(id, name, dept, salary));
                    }
                    break;

                case 2:
                    System.out.println("Displaying all employees:");

                    for (Employee ele : emplist) {
                        ele.display();
                    }
                    break;

                case 3:
                    System.out.println("Enter Employee ID to search:");
                    int searchId = sc.nextInt();

                    boolean found = false;

                    for (Employee ele : emplist) {
                        if (ele.id == searchId) {
                            ele.display();
                            found = true;
                            break;
                        }
                    }

                    if (!found) {
                        System.out.println("Employee not found!");
                    }
                    break;

                case 4:
                    System.out.println("Enter Employee ID to update:");
                    int updateId = sc.nextInt();

                    boolean updated = false;

                    for (Employee ele : emplist) {
                        if (ele.id == updateId) {

                            System.out.println("Enter new Name:");
                            ele.name = sc.next();

                            System.out.println("Enter new Department:");
                            ele.department = sc.next();

                            System.out.println("Enter new Salary:");
                            ele.salary = sc.nextInt();

                            updated = true;
                            System.out.println("Employee updated successfully.");
                            break;
                        }
                    }

                    if (!updated) {
                        System.out.println("Employee not found!");
                    }
                    break;

                case 5:
                    System.out.println("Enter Employee ID to delete:");
                    int deleteId = sc.nextInt();

                    boolean deleted = false;

                    for (int i = 0; i < emplist.size(); i++) {
                        if (emplist.get(i).id == deleteId) {
                            emplist.remove(i);
                            deleted = true;
                            System.out.println("Employee deleted successfully.");
                            break;
                        }
                    }

                    if (!deleted) {
                        System.out.println("Employee not found!");
                    }
                    break;

                case 6:
                    System.out.println("Total Employees: " + emplist.size());
                    break;

                case 7:
                    System.out.println("Exiting program.");
                    break;

                default:
                    System.out.println("Invalid choice.");
            }

        } while (choice != 7);

        sc.close();
    }
}
