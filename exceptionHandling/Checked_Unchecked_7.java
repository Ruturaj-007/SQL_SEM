import java.io.FileInputStream;
import java.io.IOException;

public class Checked_Unchecked_7 {
    public static void main(String[] args) {

        // checked exception
        try {
            FileInputStream fis = new FileInputStream("test.txt");
            fis.close();
            
        } catch (IOException e) {
            System.out.println("Checked Exception: " + e.getMessage());
        }        

        // unchecked exception
        try {
            String str = null;
            System.out.println(str.length());
        } catch (NullPointerException e) {
            System.out.println("Unchecked exception cannot access null object");
        }

        System.out.println("Program continues...");
    }
}
