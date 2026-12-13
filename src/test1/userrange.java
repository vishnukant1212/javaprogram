package test1;

import java.util.Scanner;

public class userrange {
	public static void main(String[] args) {
		Scanner scanner=new Scanner(System.in);
		
		System.out.println("enter first range");
		int a=scanner.nextInt();
		System.out.println("enter second range");
		int b=scanner.nextInt();
		
		int sum=0,mul=1;
		for (int i=a;i<=b;i++) {
			sum+=i;
			mul*=1;
			
		}
		System.out.println("addition :"+sum);
		System.out.println("multiplication :"+mul);
		
	}

}
