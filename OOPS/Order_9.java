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
    int PO_OrderNo;
    double PO_bill_amount;

    void accept(Scanner sc) {
        System.out.print("Enter Order ID: ");
        id = sc.nextInt();
        sc.nextLine();

        System.out.print("Enter Description: ");
        description = sc.nextLine();

        System.out.print("Enter Customer Name: ");
        customerName = sc.nextLine();

        System.out.print("Enter PO Order Number: ");
        PO_OrderNo = sc.nextInt();

        System.out.print("Enter PO Bill Amount: ");
        PO_bill_amount = sc.nextDouble();
    }

    void display() {
        System.out.println("Order ID: " + id);
        System.out.println("Description: " + description);
        System.out.println("Customer Name: " + customerName);
        System.out.println("PO Order Number: " + PO_OrderNo);
        System.out.println("PO Bill Amount: " + PO_bill_amount);
        System.out.println("----------------------");
    }
}

class SalesOrder extends Order {
    String vendorName;
    int Sales_OrderNo;
    double Sales_bill_amount;

    void accept(Scanner sc) {
        System.out.print("Enter Order ID: ");
        id = sc.nextInt();
        sc.nextLine();

        System.out.print("Enter Description: ");
        description = sc.nextLine();

        System.out.print("Enter Vendor Name: ");
        vendorName = sc.nextLine();

        System.out.print("Enter Sales Order Number: ");
        Sales_OrderNo = sc.nextInt();

        System.out.print("Enter Sales Bill Amount: ");
        Sales_bill_amount = sc.nextDouble();
    }

    void display() {
        System.out.println("Order ID: " + id);
        System.out.println("Description: " + description);
        System.out.println("Vendor Name: " + vendorName);
        System.out.println("Sales Order Number: " + Sales_OrderNo);
        System.out.println("Sales Bill Amount: " + Sales_bill_amount);
        System.out.println("----------------------");
    }
}

public class Order_9 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // Creating 5 Purchase Order objects
        PurchaseOrder[] po = new PurchaseOrder[5];

        for (int i = 0; i < 5; i++) {
            System.out.println("\nEnter Purchase Order " + (i + 1) + " Details:");

            po[i] = new PurchaseOrder();
            po[i].accept(sc);
        }

        // Creating 5 Sales Order objects
        SalesOrder[] so = new SalesOrder[5];

        for (int i = 0; i < 5; i++) {
            System.out.println("\nEnter Sales Order " + (i + 1) + " Details:");

            so[i] = new SalesOrder();
            so[i].accept(sc);
        }

        // Finding top 2 Purchase Orders
        PurchaseOrder highestPO = po[0];
        PurchaseOrder secondPO = po[1];

        if (secondPO.PO_bill_amount > highestPO.PO_bill_amount) {
            PurchaseOrder temp = highestPO;
            highestPO = secondPO;
            secondPO = temp;
        }

        for (int i = 2; i < po.length; i++) {
            if (po[i].PO_bill_amount > highestPO.PO_bill_amount) {
                secondPO = highestPO;
                highestPO = po[i];
            }
            else if (po[i].PO_bill_amount > secondPO.PO_bill_amount) {
                secondPO = po[i];
            }
        }

        // Finding top 2 Sales Orders
        SalesOrder highestSO = so[0];
        SalesOrder secondSO = so[1];

        if (secondSO.Sales_bill_amount > highestSO.Sales_bill_amount) {
            SalesOrder temp = highestSO;
            highestSO = secondSO;
            secondSO = temp;
        }

        for (int i = 2; i < so.length; i++) {
            if (so[i].Sales_bill_amount > highestSO.Sales_bill_amount) {
                secondSO = highestSO;
                highestSO = so[i];
            }
            else if (so[i].Sales_bill_amount > secondSO.Sales_bill_amount) {
                secondSO = so[i];
            }
        }

        // Display top 2 Purchase Orders
        System.out.println("\n--- Top 2 Purchase Orders ---");

        System.out.println("\nHighest Purchase Order:");
        highestPO.display();

        System.out.println("\nSecond Highest Purchase Order:");
        secondPO.display();

        // Display top 2 Sales Orders
        System.out.println("\n--- Top 2 Sales Orders ---");

        System.out.println("\nHighest Sales Order:");
        highestSO.display();

        System.out.println("\nSecond Highest Sales Order:");
        secondSO.display();

        sc.close();
    }
}

