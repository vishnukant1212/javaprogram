package com.tka.operator_4;

import java.util.Scanner;

public class even_odd {
	public static void main(String[] args) {
		Scanner scanner=new Scanner(System.in);
		
		System.out.println("Enter Number :");
	
		int y=scanner.nextInt();
		System.out.println("numbers :"+y);
		
		if(y%2==0) {
			System.out.println("number are even" +y);
			
		}
		else {
			System.out.println("number are odd" +y);
			
			
		}
		scanner.close();
		
	}

}
