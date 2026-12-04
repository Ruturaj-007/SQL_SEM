package OOPS;

interface Manager {
    void showDetails();
}

class HrManager implements Manager {
    public void showDetails() {
        System.out.println("Manager Name: Ruturaj");
        System.out.println("Department: Human Resources");
        System.out.println("Role: HR Manager");
    }
}

public class Interface_5 {
    public static void main(String[] args) {
        HrManager obj = new HrManager();
        obj.showDetails();
    }
}
