package com.method_4;

public class fcatorialNumbermain {
	public static void main(String[] args) {
		
		factorialNumber a=new factorialNumber();
		int r=a.factorials(5);
		System.out.println(r);
		
		a.digitoffactorial(r);
		a.sumoffactorial(r);
	}

}
