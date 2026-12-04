package OOPS;
import java.util.Scanner;

abstract class Order {
    int id;
    String description;

    abstract void accept(Scanner sc);
    abstract void display();
}

class PurchaseOrder extends Order {
String customerName;

    void accept(Scanner sc) {
        System.out.print("Enter Order ID: ");
        id = sc.nextInt();
        sc.nextLine();

        System.out.print("Enter Description: ");
        description = sc.nextLine();

        System.out.print("Enter Customer Name: ");
        customerName = sc.nextLine();
    }

    void display() {
        System.out.println("Order ID: " + id);
        System.out.println("Description: " + description);
        System.out.println("Customer Name: " + customerName);
    }
}

class SalesOrder extends Order {
    String vendorName;

    void accept(Scanner sc) {
        System.out.println("Enter Order ID:");
        id= sc.nextInt();

        System.out.println("Enter description: ");
        description = sc.nextLine();

        System.out.println("Enter Vendor name: ");
        vendorName = sc.nextLine();
    }

    void display() {
        System.out.println("Order ID: " + id);
        System.out.println("Description: " + description);
        System.out.println("Vendor Name: " + vendorName);
    }
}
public class Purchase_3 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        PurchaseOrder[] p = new PurchaseOrder[5];
        SalesOrder[] s = new SalesOrder[5];

        System.out.println("Enter Purchase Order Details");

        for (int i = 0; i < 5; i++) {
            p[i] = new PurchaseOrder();
            System.out.println("\nPurchase Order " + (i + 1));
            p[i].accept(sc);
        }

        System.out.println("\nEnter Sales Order Details");

        for (int i = 0; i < 5; i++) {
            s[i] = new SalesOrder();
            System.out.println("\nSales Order " + (i + 1));
            s[i].accept(sc);
        }

        System.out.println("\n--- Purchase Order Details ---");

        for (int i = 0; i < 5; i++) {
            p[i].display();
        }

        System.out.println("\n--- Sales Order Details ---");

        for (int i = 0; i < 5; i++) {
            s[i].display();
        }

        sc.close();

    }
}
