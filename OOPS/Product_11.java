
package OOPS;

import java.util.Scanner;

class InvalidProductException extends Exception {
    InvalidProductException(String message) {
        super(message);
    }
}

public class Product_11 {

    static void validateProduct(int productCode, String productName, double weight)
            throws InvalidProductException {

        if (weight > 150) {
            throw new InvalidProductException(
                "Invalid Product! Weight must not exceed 150."
            );
        }

        System.out.println("\n--- Product Details ---");
        System.out.println("Product Code: " + productCode);
        System.out.println("Product Name: " + productName);
        System.out.println("Product Weight: " + weight);
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter Product Code: ");
        int code = sc.nextInt();
        sc.nextLine();

        System.out.print("Enter Product Name: ");
        String name = sc.nextLine();

        System.out.print("Enter Product Weight: ");
        double weight = sc.nextDouble();

        try {
            validateProduct(code, name, weight);
        }
        catch (InvalidProductException e) {
            System.out.println(e.getMessage());
        }

        sc.close();
    }
}
