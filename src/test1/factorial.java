package test1;

import java.util.Scanner;

public class factorial {
	public static void main(String[] args) {
		
		Scanner scanner=new Scanner(System.in);
		System.out.println("Enter the no");
		int a=scanner.nextInt();
		int fact=1;
		for(int i=1;i<=a;i++) {
			fact*=i;
		}
		System.out.println(fact);
	}

}
