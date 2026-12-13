package com.method_4;

public class perfectNumber {
	public boolean perfect(int no) {
		int fact=no;int sum=0;
		for (int i=1;i<no;i++) {
			if(no%i==0)
				sum=sum+i;
		}
				
		
	if (sum==fact)
		return true;
	else
		return false;
		
	}
	public void countofPerfect(int a,int b) {
		int count=0;
		for(int i=a;i<=b;i++) {
			if(perfect(i))
				count++;
		}
		System.out.println("count :"+count);
	}

}
