package com.practical;

import java.util.Scanner;

public class Reverse_digit {
	public static void main(String[] args) {
		Scanner scanner=new Scanner(System.in);
		
		System.out.println("Enter the value...");
		int y=scanner.nextInt();
		int n=0;
		while (y>0) {
			n=y%10;
			
			y/=10;
			System.out.print(n);
		}
	}

}
