package com.loop;

public class countDigit {
	public int counts(int a) {
		int count=0;
		while(a>0) {
			int d=a%10;
			count++;
			a=a/10;
		}
		return count;
	}
public int reverse(int a) {
	int rev=0;
	while(a>0) {
		int d=a%10;
		rev=(rev*10)+d;
		a=a/10;
			
		}
	return rev;
	}
		
	

}
