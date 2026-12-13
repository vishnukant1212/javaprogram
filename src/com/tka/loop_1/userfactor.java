package com.tka.loop_1;

import java.util.Scanner;

public class userfactor {
	public static void main(String[] args) {
	Scanner sc=new Scanner(System.in);
	System.out.println("Enter the first number");
	int num1=sc.nextInt();
	int count=0;
	for(int i=1;i<num1;i++) {
		if(num1%i==0) {
			count++;
		}
	}
	System.out.println(count);
	}

}
