package Continueandbreak;

import java.util.Scanner;

public class uerprint {
	public static void main(String[] args) {
		Scanner sc =new Scanner(System.in);
		System.out.println("Enter the first number");
		int num1=sc.nextInt();
		System.out.println("Enter the first number");
		int num2=sc.nextInt();
		for(int i= num1;i<=num2;i++) {
			if(i%4==0 && i%7==0)
				break;
			
			System.out.println(i);
			
			
		}
	}

}
