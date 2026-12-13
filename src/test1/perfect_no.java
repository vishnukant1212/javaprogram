
package test1;

import java.util.Scanner;

public class perfect_no {

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        System.out.println("Enter the number...");

        int a = scanner.nextInt();
        int sum = 0;

        for (int i = 1; i < a; i++) {

            if (a % i == 0) {
                sum = sum + i;
            }
        }

        if (a == sum) {
            System.out.println("Perfect number: " + a);
        } else {
            System.out.println("Number is not perfect: " + a);
        }

        scanner.close();
    }
}

