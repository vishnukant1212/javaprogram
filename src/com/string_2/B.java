package com.string_2;

import java.util.Scanner;

public class B {

    private static Scanner scanner = new Scanner(System.in);

    public static void main(String[] args) {

        System.out.println("Enter name");
        String s = scanner.nextLine();

        B obj = new B();
       obj.printvowels(s);
        System.out.println();
        obj.printReverse(s);
        System.out.println();
        obj.lowerCase(s);
        System.out.println();
        obj.UpperCase(s);
        
    }

    public void printvowels(String s) {

        String str = "aeiouAEIOU";

        int vowels = 0;
        int spaces = 0;
        int count = 0;

        for (int i = 0; i < s.length(); i++) {

            char ch = s.charAt(i);

            if (str.contains(String.valueOf(ch))) {
                vowels++;
            }

            if (ch == ' ') {
                spaces++;
            }

            count++;
        }

        System.out.println("Vowels = " + vowels);
        System.out.println("Spaces = " + spaces);
        

    }
    public void printReverse(String str) {
    	
    	for (int i=str.length() -1;i>=0;i--) {
    		System.out.print(str.charAt(i));
    	}
    }
    public void lowerCase(String str) {
    	String s1=" ";
//    	System.out.println( " ");
//    	s1=str.toLowerCase();
//    	System.out.println(s1);
    	 for (int i = 0; i < str.length(); i++) {

    	        char ch = str.charAt(i);

    	        if (ch >= 'A' && ch <= 'Z') {
    	            ch = (char)(ch + 32);
    	        }

    	        s1 = s1 + ch;
    	    }

    	    System.out.println(s1);
    }
    public void UpperCase(String str) {
    	String s1= " ";
    	 for (int i = 0; i < str.length(); i++) {

 	        char ch = str.charAt(i);

 	        if (ch >= 'a' && ch <= 'z') {
 	            ch = (char)(ch - 32);
 	        }

 	        s1 = s1 + ch;
 	    }

 	    System.out.println(s1);
 
    }
}
	
		

	
	

