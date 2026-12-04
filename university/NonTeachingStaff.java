package university;

public class NonTeachingStaff extends Employee {
    String department;

    public NonTeachingStaff(int id, String name, String department) {
        super(id, name);
        this.department = department;
    }

    public void showDetails() {
        System.out.println("Non-Teaching Staff Details");
        System.out.println("ID: " + id);
        System.out.println("Name: " + name);
        System.out.println("Department: " + department);
    }
}

