package com.practical;

import java.util.Scanner;

public class odd_digit {
	public static void main(String[] args) {
		
		Scanner scanner=new Scanner(System.in);
		
		System.out.println("Enter the no...");
		int no=scanner.nextInt();
		
	int a;
	while(no>0) {
		a=no%10;
		if(a%2 !=0)
			System.out.println(a);
		no/=10;
		
	}
	}

}
