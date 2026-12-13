package com.method;



public class numberTask {
	
	
	public void sumofRange(int a,int b) {
		
		
		int sum=0;
		for(int i=a;i<=b;i++) {
			sum=sum+i;
		
			
		}
		System.out.println(sum);
			
		}
	public void countofdigit(int a) {
		int count=0;
		while(a>0) {
			int d=a%10;    
			System.out.println(d);
			count++;
			a/=10;
		}
		System.out.println("countofdigit :"+count);
	}
	
	}


