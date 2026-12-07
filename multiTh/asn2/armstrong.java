package asn2;

import java.util.Scanner;

public class armstrong {
    public static void main(String[] args) {
        System.out.println("Enter a number: ");
        Scanner sc = new Scanner(System.in);

        int num = sc.nextInt();
        System.out.println(ArmstrongOrNot(num));
    }

    static boolean ArmstrongOrNot(int num) {
        int originalNum = num;
        int sum = 0;

        while (num > 0) {
            int digit = num % 10;
            sum = sum + (digit * digit * digit);
            num = num / 10;
        }
        if (originalNum == sum) {
            return true;
        }
        return false;
    }
}
