import java.util.Scanner;

public class Divide {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter numerator: ");
        int a = sc.nextInt();

        System.out.print("Enter denominator: ");
        int b = sc.nextInt();

        try {
            int res = divide(a,b);
            System.out.println("Result : " + res);            
        } catch (ArithmeticException e) {
            System.out.println(e.getMessage());
        } finally {
            System.out.println("Always Runs");
        }
        sc.close();
    }

    static int divide (int a, int b) {
        if (b==0) {
            throw new ArithmeticException("Cannot divide by zero");
        }

        return a / b;
    }
}