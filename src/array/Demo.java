package array;

import java.util.Scanner;

public class Demo {

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        int arr[] = new int[5];

        Demo demo = new Demo();
        demo.accept(arr);
        demo.display(arr);
        
    }

    public void accept(int array[]) {

        Scanner scanner = new Scanner(System.in);
        System.out.print("Enter Array number: ");
        for (int i = 0; i < array.length; i++) {
            array[i] = scanner.nextInt();
        }
    }
    public void display(int array[] ) {
    	 System.out.println("Array elements are:");

         for (int i = 0; i < array.length; i++) {
             System.out.print(array[i]+" ");
         }
	}
}