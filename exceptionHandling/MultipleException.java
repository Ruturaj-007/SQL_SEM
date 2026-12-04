import java.util.Scanner;

public class MultipleException {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter a number: ");
        String input = sc.nextLine();

        try {
            int num = Integer.parseInt(input);
            int res = num / 0;
            System.out.println("Result : " + res);
        } catch (NumberFormatException e) {
            System.out.println("Invalid number format!!");
        } catch (ArithmeticException e) {
            System.out.println("Cannot divide by zero");
        }

        sc.close();
    }
}