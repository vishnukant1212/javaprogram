package com.array_3;

import java.util.Scanner;

public class NetflixMain {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int a[]=new int[5];
        
        Netflix.addToArray(a);
        Netflix.show(a);
        Netflix.sortBySubscription();
        Netflix.show(a);
        

        int ch;
        do {
        	System.out.println("===================================================");
            System.out.println("\nShow option to Netflix -: ");
            System.out.println(" 1. Add Customer\n 2. Search Customer\n 3. Update Customer\n 4. Delete Customer\n 5. Show All Customer\n 0. Exit");
            System.out.print("User, enter Netflix option -: ");
            ch = scanner.nextInt();

            if (ch >= 1 && ch <= 5) {
                Netflix.options(ch);
            } else if (ch != 0) {
                System.out.println("Invalid option! Please choose between 1 and 5.");
            }
            System.out.println("===================================================");
        } while (ch != 0);

        System.out.println("Thank you for visiting again ✌️🙋");
        scanner.close();
    }
}




