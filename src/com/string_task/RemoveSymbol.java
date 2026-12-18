package com.string_task;

import java.util.Scanner;

public class RemoveSymbol {
	private static Scanner scanner=new Scanner(System.in);
	
	public static void main(String[] args) {
		
		System.out.println("Enter String Name with special  symbol -: ");
		String str=scanner.nextLine();
		
		RemoveSymbol r=new RemoveSymbol();
		r.symbol(str);
	}
	public void symbol(String s) {
		for (int i = 0; i < s.length(); i++) {
			char ch=s.charAt(i);
			if((ch>='a' && ch<='z') || (ch>='A' && ch<='Z')|| (ch>='0' && ch<='9')|| ch==' ') 
				System.out.print(ch);
		}
	}

}
