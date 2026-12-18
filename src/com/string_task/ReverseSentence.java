package com.string_task;

import java.util.Scanner;

public class ReverseSentence {
	private static Scanner scanner=new Scanner(System.in);
	
	public static void main(String[] args) {
		
		System.out.println("Enter String Name");
		String str=scanner.nextLine();
		
		ReverseSentence r=new ReverseSentence();
		r.sentane(str);
	}
	public void sentane(String s) {
		
		String words []= s.split(" ");

			for (int j = words.length - 1; j >= 0; j--) {
				System.out.print(words[j]);
			       if(j>0)
			         System.out.print(" ");
			}
	}

}