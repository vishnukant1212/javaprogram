package com.practical;

import java.util.Scanner;

public class Count_digit {
	public static void main(String[] args) {
		Scanner scanner=new Scanner(System.in);
		
		System.out.println("Enter the value...");
		int no=scanner.nextInt();
		
	int count=0;
	
	while(no>0) {
		no%=10;
		no/=10;
		count++;
		
	}
	System.out.println("number of count of digit :"+count);
	
	
		}

}
