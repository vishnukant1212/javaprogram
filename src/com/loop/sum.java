package com.loop;

public class sum {
	public void sums(int a,int b) {
		int sum=0;
		for(int i=a;i<=b;i++) {
			sum=sum+i;
		}
		System.out.println("sum :-"+sum);
	}
	public int mul(int a,int b) {
		int mul=1;
		for (int i=a;i<=b;i++) {
			mul=mul*i;
		}
		return mul;
	}

}
