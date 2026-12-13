package com.practical;

import java.util.Scanner;

public class palindrome {
	public static void main(String[] args) {
		Scanner scanner=new Scanner(System.in);
		
		System.out.println("Enter the value..");
		int no=scanner.nextInt();
		
		int rev=0,pal=0;
		while(no>0) {
			no%=10;
			rev=(rev*10)+no;
			no/=10;
			rev=pal;
			
		}
		if(no==pal)
		System.out.println("no is pal");
		else
			System.out.println("no is not pal");
		
	}

}
