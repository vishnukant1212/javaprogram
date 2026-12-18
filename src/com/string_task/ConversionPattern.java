package com.string_task;

import java.util.Scanner;

public class ConversionPattern {
	
	private static Scanner scanner=new Scanner(System.in);
	
	public static void main(String[] args) {
		System.out.println("Enter String Name -: ");
		String str=scanner.nextLine();
		
		ConversionPattern c1=new ConversionPattern();
		c1.convertString(str);
		
	}
	public void convertString(String s) {
		
		for (int i = 0; i < s.length(); i++) {
			char ch=s.charAt(i);
			if (i==0 || s.charAt(i - 1)==' ') {
				if (ch>='a' && ch<='z') 
					ch =(char)(ch-32);
			}
			else {
				if(ch>='A' && ch <='Z') 
					ch=(char)(ch+32);
			}
			System.out.print(ch);
		}
		System.out.println();
	}
	

}
