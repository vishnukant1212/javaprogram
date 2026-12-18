package com.string_task;
import java.util.Arrays;
import java.util.Scanner;

public class Reverse {
	private static Scanner scanner = new Scanner(System.in);

	public String reversed(String s) {
		String rev = "";
		for (int i = s.length() - 1; i >= 0; i--) {
			rev = rev + s.charAt(i);
		}
		return rev;
	}

	public int digitCount(String s) {
		int count = 0;
		for (int i = 0; i < s.length(); i++) {
			if (s.charAt(i) >= '0' && s.charAt(i) <= '9')
				count++;
		}
		return count;
	}

	public String removeDigit(String s) {
		String remove = "";
		for (int i = 0; i < s.length(); i++) {
			if (!(s.charAt(i) >= '0' && s.charAt(i) <= '9'))
				remove = remove + s.charAt(i);
		}
		return remove;
	}

	public String symbolRemove(String s) {
		String symbol = "";
		for (int i = 0; i < s.length(); i++) {
			char ch = s.charAt(i);
			if ((ch >= 'a' && ch <= 'z') || (ch >= 'A' && ch <= 'Z') || (ch >= '0' && ch <= '9') || ch == ' ')
				symbol = symbol + ch;
		}
		return symbol;
	}

	public String lowerCase(String s) {
		String lower = "";
		for (int i = 0; i < s.length(); i++) {
			char ch = s.charAt(i);
			if (ch >= 'A' && ch <= 'Z')
				ch = (char) (ch + 32);
			lower = lower + ch;
		}
		return lower;
	}

	public String upperCase(String s) {
		String upper = "";
		for (int i = 0; i < s.length(); i++) {
			char ch = s.charAt(i);
			if (ch >= 'a' && ch <= 'z')
				ch = (char) (ch - 32);
			upper = upper + ch;
		}
		return upper;
	}

	public String removerSpace(String s) {
		String[] space = s.split(" ");
		String word = "";
		for (int i = 0; i < space.length; i++) {
			word = word + space[i];
		}
		return word;
	}

	public void palindrome(String s) {
		s = removeDigit(s);
		s = symbolRemove(s);
		s = removerSpace(s);
		s = lowerCase(s);

		if (s.isEmpty()) {
			System.out.println("it is Not Palindrome !!!");
			return;
		}

		String t1 = reversed(s);

		if (s.equals(t1))
			System.out.println("it is Palindrome ...");
		else
			System.out.println("it is Not Palindrome !!!");
	}

	public void anagram(String s, String s1) {
		s = removeDigit(s);
		s = symbolRemove(s);
		s = removerSpace(s);
		s = lowerCase(s);

		s1 = removeDigit(s1);
		s1 = symbolRemove(s1);
		s1 = removerSpace(s1);
		s1 = lowerCase(s1);

		char ch1[] = s.toCharArray();
		char ch2[] = s1.toCharArray();

		Arrays.sort(ch1);
		Arrays.sort(ch2);

		String t1 = new String(ch1);
		String t2 = new String(ch2);

		if (t1.equals(t2)) {
			System.out.println("it is Anagram ...");
		} else {
			System.out.println("it is not Anagram");
		}
	}
	public void panagram(String s) {
		s = removeDigit(s);
		s = symbolRemove(s);
		s = removerSpace(s);
		s = lowerCase(s);

		 boolean match = true;
		    for (char ch = 'a'; ch <= 'z'; ch++) {
		        if (s.indexOf(ch) == -1) {
		        	match=false;
		            break;
		        }
		    }
		    if (match) 
		        System.out.println("it is Panagram ...");
		    else 
		        System.out.println("it is not Panagram");
	}
}
			
		
		

	


