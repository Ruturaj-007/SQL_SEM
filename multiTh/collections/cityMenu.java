// Q2. Write menu driven program using Collection as per program performs the following operations:
// 1. Accept N city names and store them in an ArrayList.
// 2. Display all city names.
// 3. Remove a city using its index position.
// 4. Search whether a city exists in the ArrayList.
// 5. Display the updated ArrayList.
// 6. Exit.

package collections;

import java.util.ArrayList;
import java.util.Scanner;

public class cityMenu {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        ArrayList<String> cities = new ArrayList<>();
        int choice;

        do {
            System.out.println("\n1. Accept Cities");
            System.out.println("2. Display Cities");
            System.out.println("3. Remove City by Index");
            System.out.println("4. Search City");
            System.out.println("5. Display Updated ArrayList");
            System.out.println("6. Exit");

            System.out.println("Enter your choice:");
            choice = sc.nextInt();

            switch (choice) {
                case 1:
                    System.out.println("Enter number of cities");
                    int n = sc.nextInt();

                    for (int i = 0; i < n; i++) {
                        cities.add(sc.next());
                    }
                    break;
                case 2: 
                    System.out.println("Displayig all city names: ");
                        System.out.println(cities);
                    break;
                case 3:
                    System.out.println("Enter index number: ");
                    int index = sc.nextInt();

                    if (index >= 0 && index < cities.size()) {
                        cities.remove(index);
                        System.out.println("City removed succesfully!!!");
                    } else {
                        System.out.println("Invalid index!!");
                    }
                    break;
                case 4:
                    System.out.println("Enter city to search: ");
                    String city = sc.next();

                    if (cities.contains(city)) {
                        System.out.println("City found!!");
                    } else {
                        System.out.println("City not found!!");
                    }
                    break;
            
                case 5:
                    System.out.println("Updated ArrayList: " + cities);
                    break;

                case 6:
                    System.out.println("Exiting program.");
                    break;

                default:
                    System.out.println("Invalid choice.");
            }

        } while(choice!=6);
                sc.close();
    }
}
