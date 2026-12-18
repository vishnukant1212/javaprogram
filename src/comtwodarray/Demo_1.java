package comtwodarray;

import java.util.Scanner;

public class Demo_1 {
    private static Scanner scanner = new Scanner(System.in);

    public static void main(String[] args) {
        int a[][] = new int[3][3];
        int b[][] = new int[3][3];
        int c[][] = new int[3][3];

        Demo_1 b1 = new Demo_1();
        
        b1.accept(a);
        b1.accept(b); 

        b1.addArray(a, b, c);
        System.out.println("Addition of 2D array -: ");
        b1.display(c);

        System.out.println("Subtraction of 2D array -: ");
        b1.subArray(a, b, c);
        b1.display(c);
    }

    public void accept(int a[][]) {
        System.out.println("ENTER array elements -: ");
        for (int i = 0; i < a.length; i++) {
            for (int j = 0; j < a[i].length; j++) {
                a[i][j] = scanner.nextInt();
            }
        }
    }

    public void addArray(int x[][], int y[][], int z[][]) {
        for (int i = 0; i < x.length; i++) {
            for (int j = 0; j < x[i].length; j++) {
                z[i][j] = x[i][j] + y[i][j];
            }
        }
    }

    public void subArray(int x[][], int y[][], int z[][]) {
        for (int i = 0; i < x.length; i++) {
            for (int j = 0; j < x[i].length; j++) {
                z[i][j] = x[i][j] - y[i][j];
            }
        }
    }

    public void display(int a[][]) {
        for (int i = 0; i < a.length; i++) {
            for (int j = 0; j < a[i].length; j++) {
                System.out.print(a[i][j] + " ");
            }
            System.out.println();
        }
    }
}