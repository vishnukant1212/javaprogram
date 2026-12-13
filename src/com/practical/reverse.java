package com.practical;

import java.util.Scanner;

public class reverse {
	public static void main(String[] args) {
		Scanner scanner=new Scanner(System.in);
		System.out.println("Enter the value...");
		int y=scanner.nextInt();
		int n=0;
		while(y>0) {
		System.out.println("Y -:"+y);
		n=y%10;
		System.out.println("N -:"+n);
		y=y/10;
	}
	}

}
