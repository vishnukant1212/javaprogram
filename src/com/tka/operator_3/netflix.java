package com.tka.operator_3;

import java.util.Scanner;

public class netflix {
	
	public static void main(String[] args) {
		
		Scanner scanner=new Scanner(System.in);
		
		System.out.println("customer name :");
		String name=scanner.next();
		
		System.out.println("customer phone number :");
		long phone=scanner.nextLong();
		
		System.out.println("customer email_id :");
		String email_id=scanner.next();
		
		System.out.println("subscription ampount :");
		double amount=scanner.nextDouble();
		
		System.out.println();
		
		System.out.println("customer name :"+name);
		System.out.println("customer phone number :"+phone);
		System.out.println("customer email_id :"+email_id);
		System.out.println("subscription ampount :"+amount +"/-");
		
		
		
		
		
	
	}

}
