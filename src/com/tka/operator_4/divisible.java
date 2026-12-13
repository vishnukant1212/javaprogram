package com.tka.operator_4;

import java.util.Scanner;

public class divisible {
	public static void main(String[] args) {
		Scanner scanner=new Scanner(System.in);
		System.out.println("Enter the number :");
		int no=scanner.nextInt();
		
		if(no%4==0 && no%7==0 )
			System.out.println("divisible by 4 and 7 : "+no);
		else
			System.out.println("not divisible");
			
			
	}

}
