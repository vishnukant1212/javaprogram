package com.loop;

public class palindromes {
	public void palindromes(int a) {
		int temp=a;
		int rev=0;
		while(a>0) {
			
			int d=a%10;
			rev=(rev*10)+d;
			a=a/10;
			
					
		}
		if (temp==rev)
			System.out.println("palindrome :"+temp);
		else
			System.out.println("not palindrome");
	}

}
