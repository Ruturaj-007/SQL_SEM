
package OOPS;

import java.util.Scanner;

class Product {
    int productId;
    String productName;
    int quantity;
    int price;

    // Parameterized Constructor
    Product(int id, String name, int qty, int price) {
        this.productId = id;
        this.productName = name;
        this.quantity = qty;
        this.price = price;
    }

    // Calculate Total Cost
    int calculateTotalCost() {
        return quantity * price;
    }

    // Accept Product Details
    void accept(Scanner sc) {
        System.out.print("Enter Product ID: ");
        productId = sc.nextInt();
        sc.nextLine();

        System.out.print("Enter Product Name: ");
        productName = sc.nextLine();

        System.out.print("Enter Quantity: ");
        quantity = sc.nextInt();

        System.out.print("Enter Price: ");
        price = sc.nextInt();
    }

    // Display Product Details
    void display() {
        System.out.println("Product ID: " + productId);
        System.out.println("Product Name: " + productName);
        System.out.println("Quantity: " + quantity);
        System.out.println("Price: " + price);
        System.out.println("Total Cost: " + calculateTotalCost());
        System.out.println("----------------------");
    }
}

public class Product_6 {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        // Creating 10 Product Objects
        Product[] obj = new Product[10];

        for (int i = 0; i < 10; i++) {
            System.out.println("\nEnter Product " + (i + 1) + " Details:");

            obj[i] = new Product(0, "", 0, 0);
            obj[i].accept(sc);
        }

        // Display Product Details
        for (int i = 0; i < 10; i++) {
            obj[i].display();
        }

        // Finding Top Two Products
        Product[] products = {obj[0], obj[1], obj[2], obj[3], obj[4],
                              obj[5], obj[6], obj[7], obj[8], obj[9]};

        Product highest = products[0];
        Product secondHighest = products[1];

        if (secondHighest.price > highest.price) {
            Product temp = highest;
            highest = secondHighest;
            secondHighest = temp;
        }

        for (int i = 2; i < products.length; i++) {
            if (products[i].price > highest.price) {
                secondHighest = highest;
                highest = products[i];
            } 
            else if (products[i].price > secondHighest.price) {
                secondHighest = products[i];
            }
        }

        System.out.println("\n--- Highest Price Product ---");
        highest.display();

        System.out.println("\n--- Second Highest Price Product ---");
        secondHighest.display();

        sc.close();
    }
}
