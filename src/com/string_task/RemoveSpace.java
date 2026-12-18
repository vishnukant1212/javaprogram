package com.string_task;

import java.util.Scanner;

public class RemoveSpace {
	private static Scanner scanner=new Scanner(System.in);
	
	public static void main(String[] args) {

		System.out.println("Enter String Name");
		String str=scanner.nextLine();
		
		RemoveSpace s=new RemoveSpace();
		s.spaceRemove(str);
	}
	public void spaceRemove(String s) {
		String words []= s.split(" ");
		for (int i = 0; i < words.length; i++) {
			System.out.print(words[i]);
		}
	}

}
