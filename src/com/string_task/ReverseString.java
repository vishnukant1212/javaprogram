package com.string_task;

import java.util.Scanner;

public class ReverseString {
	private static Scanner scanner=new Scanner(System.in);
	
	public static void main(String[] args) {
		
		System.out.println("Enter String Name");
		String str=scanner.nextLine();
		
		ReverseString d=new ReverseString();
		d.string(str);
	}
	
public void string(String s) {
		
		String words []= s.split(" ");

			for (int j = words.length - 1; j >= 0; j--) {
				System.out.print(words[j]);
			       if(j>0)
			         System.out.print(" ");
			}
	}

}
