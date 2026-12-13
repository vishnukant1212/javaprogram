package com.method_1;

public class arithmetic {
	public static void addition(int a,int b) {
		int c=a+b;
		System.out.println("Addddition :"+c);
	}
	public static void substraction(int a,int b) {
		int c=a-b;
		System.out.println("substraction :"+c);
	}
	public static void multiplication(int a,int b) {
		int c=a*b;
		System.out.println("multiplication :"+c);
	}
	public static void division(int a,int b) {
		if(b !=0) {
			int c=a/b;
			System.out.println("division :"+c);
		}
		else
		System.out.println("not divisible by zero");
	}


}

