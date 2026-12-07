package collections;

import java.util.ArrayList;
import java.util.Scanner;

public class names {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        ArrayList<String> cities = new ArrayList<>();  
        System.out.println("Enter number of cities: ");
        int n = sc.nextInt();

        for (int i=0; i<n; i++) {
            System.out.println("Enter city name");
            cities.add(sc.next());
        }

        System.out.println("City names : " + cities);
        
        cities.clear();
        
        System.out.println("City names : " + cities);
        
    }
}
