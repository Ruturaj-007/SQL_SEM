
import university.TeachingStaff;
import university.NonTeachingStaff;

public class Main {
    public static void main(String[] args) {

        TeachingStaff t1 = new TeachingStaff(101, "Rahul", "Java");

        NonTeachingStaff n1 = new NonTeachingStaff(102, "Amit", "Administration");

        t1.showDetails();

        System.out.println();

        n1.showDetails();
    }
}
