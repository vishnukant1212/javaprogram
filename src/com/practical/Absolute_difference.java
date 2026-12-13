package com.practical;

import java.util.Scanner;

public class Absolute_difference {
	public static void main(String[] args) {
		Scanner scanner=new Scanner(System.in);
		
		System.out.println("Enter the no...");

		int no = scanner.nextInt();

		
		int rev = 0;
		int original=0;

		while (no > 0) {
		    int digit=no%10;
		    rev = (rev * 10) + digit;
		    no = no / 10;
		}

		int diff =original-rev;
		int result;
		if(diff>0) {
			result=diff;
		}
		else {
			result=diff*-1;
		}

		
		System.out.println(result);
	}
}
