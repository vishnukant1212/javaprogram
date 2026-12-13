package com.tka.operator_3;

import java.util.Scanner;

public class Debit_card {
	public static void main(String[] args) {
		
		Scanner scanner=new Scanner(System.in);
		
		System.out.println("amount...");
		double amount=scanner.nextDouble();
		
		System.out.println("card holder name...");
		String name=scanner.next();
		
		System.out.println("card number :");
		long card=scanner.nextLong();
		
		System.out.println("expiry date :");
		String date=scanner.next();
		
		System.out.println("cvv number...");
		long cvv=scanner.nextLong();
		
		System.out.println("OTP");
		int otp=scanner.nextInt();
		
		System.out.println("amount :"+amount);
		System.out.println("card holder name :"+name);
		System.out.println("card number :"+card);
		System.out.println("expiry date :"+date);
		System.out.println("cvv number :"+cvv);
		System.out.println("otp :"+otp);
		
	
}

}
