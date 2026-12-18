package com.string_task;

import java.util.Scanner;

public class ReverseEachWord {
	private static Scanner scanner=new Scanner(System.in);
	
	public static void main(String[] args) {
		
		System.out.println("Enter String Name -: ");
		String str=scanner.nextLine();
		
		ReverseEachWord a1=new ReverseEachWord();
		
		a1.eachWord(str);
		
	}

	public void eachWord(String str) {
		
		String[] words = str.split(" ");

		for (int i = 0; i < words.length; i++) {
			String w = words[i];
			for (int j = w.length() - 1; j >= 0; j--) {
				System.out.print(w.charAt(j));
			}
			System.out.print(" ");
		}
	}
	
}