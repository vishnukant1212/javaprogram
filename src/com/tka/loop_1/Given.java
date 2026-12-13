package com.tka.loop_1;

import java.util.Scanner;

public class Given { 
	public static void main(String[] args) {
		Scanner sc =new Scanner(System.in);
		System.out.println("Enter the first number");
		int num1=sc.nextInt();
		System.out.println("Enter the first number");
		int num2=sc.nextInt();
		
		for(int num=num1;num < num2;num++) {
			if(num%2==0)
				System.out.println(num);
		}
	}

}
