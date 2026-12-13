package com.practical;

import java.util.Scanner;

public class sum_square_digit {
	public static void main(String[] args) {
		
		Scanner scanner=new Scanner(System.in);
		
		System.out.println("Enter this number...");
		int no=scanner.nextInt();
		
		int sum=0;
		while(no>0) {
			int digit=no%10;
			int result=digit*digit;
			sum=sum+result;
			no=no/10;
		}
		System.out.println("sum of square digit :"+sum);
		
	}

}
