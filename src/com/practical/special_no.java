package com.practical;

import java.util.Scanner;

public class special_no {
	public static void main(String[] args) {
	Scanner scanner=new Scanner(System.in);
	
	System.out.println("Enter the number...");
	int no=scanner.nextInt();
	
	int sum=0;  int special=no;
	int mul=1; 
	while(no>0) {
		int digit=no%10;
		sum=sum+digit;
		mul=mul*digit;
		no=no/10;
	}
	System.out.println("sum of digit : "+sum);
	System.out.println("mul of digit : "+mul);
	System.out.println();

	if(sum==mul) {
		System.out.println("Special number : "+special);
	}
	else
		System.out.println("number is not special number : "+special);
	

	
}



	
	}


