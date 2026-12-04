public class NestedTryExample_6 {
    public static void main(String[] args) {

        int arr[] = {10, 20, 30};

        try {
            // Inner try block for array access
            try {
                System.out.println("Array element: " + arr[5]);

            } catch (ArrayIndexOutOfBoundsException e) {
                System.out.println("Invalid array index!");
            }

            // Inner try block for division
            try {
                int a = 10;
                int b = 0;

                int result = a / b;
                System.out.println("Result: " + result);

            } catch (ArithmeticException e) {
                System.out.println("Cannot divide by zero!");
            }

        } catch (Exception e) {
            System.out.println("Some other exception occurred!");
        }

        System.out.println("Program continues...");
    }
}