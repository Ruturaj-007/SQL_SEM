import java.io.IOException;
import java.io.FileInputStream;

public class FileOpening_3 {
    public static void main(String[] args) {
        FileInputStream fis = null; // no file openend yet 

        try {

            fis = new FileInputStream("test.txt");

            int data; // decalring variable 

            while ((data = fis.read()) != -1) {
                System.out.println((char) data);                
            }
            // - (char) data converts the byte into a character for printing. 
        } catch (IOException e) {
            System.out.println("Error : " + e.getMessage());                
        } finally {
            try {
                if (fis != null) {
                    fis.close();
                    System.out.println("File closed successfully!!");
                }
            } catch (IOException e) {
                System.out.println("Error while closing the file ");
            }

        }

    }
}
