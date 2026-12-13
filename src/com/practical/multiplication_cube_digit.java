package com.practical;

import java.util.Scanner;

public class multiplication_cube_digit {
	public static void main(String[] args) {
		
		Scanner scanner=new Scanner(System.in);
		
		System.out.println("Enter the number...");
		int no=scanner.nextInt();
		
		int mul=1;
		while(no>0) {
			int digit=no%10;
			int a=digit*digit*digit;
			mul=mul*a;
			no=no/10;
			
		}
		System.out.println("Multiplication of cube digit :"+mul);
	}

}
