package com.method_4;

public class factorialNumber {

	public int factorials(int a) {
		int fact = 1;

		for (int i = 1; i <= a; i++) {
			fact = fact * i;

		}
		return fact;
	}

	public void digitoffactorial(int r) {

		while (r > 0) {
			int d = r % 10;
			System.out.println(factorials(d));
			r = r / 10;
		}
	}
	public void sumoffactorial(int a) {
		int sum=0;
		while (a > 0) {
			 int d = a % 10;
			sum=sum+factorials(d);
			a=a/10;
    }
		
		System.out.println("sum of factorial digit:"+sum);
	}

}
