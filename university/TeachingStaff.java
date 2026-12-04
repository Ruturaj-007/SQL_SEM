
package university;

public class TeachingStaff extends Employee {
    String subject;

    public TeachingStaff(int id, String name, String subject) {
        super(id, name);
        this.subject = subject;
    }

    public void showDetails() {
        System.out.println("Teaching Staff Details");
        System.out.println("ID: " + id);
        System.out.println("Name: " + name);
        System.out.println("Subject: " + subject);
    }
}
