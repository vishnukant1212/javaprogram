package com.string_task;

import java.util.Scanner;

	public class MainClass {
		private static Scanner scanner=new Scanner(System.in);
		
		public static void main(String[] args) {

			Reverse r=new Reverse();
			
			System.out.println("Enter String Words -: ");
			String str=scanner.nextLine();
			
			System.out.println("-------------------------------------");
			
			String s=r.reversed(str);      System.out.println("reversed -: "+s);
			
			System.out.println("-------------------------------------");
			
			int s1=r.digitCount(str);      System.out.println("count digit to String -: "+s1);
			
			System.out.println("-------------------------------------");
			
			s=r.removeDigit(str);          System.out.println("remove digit to String -: "+s);
			
			System.out.println("-------------------------------------");
			
			s=r.symbolRemove(str);        System.out.println("remove symbol to String -: "+s);
			
			System.out.println("-------------------------------------");
			
			s=r.lowerCase(str);           System.out.println("Lower case to String -: "+s);
			
			System.out.println("-------------------------------------");
			
			s=r.upperCase(str);          System.out.println("Upper case to String -: "+s);
			
			System.out.println("-------------------------------------");
			
			s=r.removerSpace(str);         System.out.println("remove Space -: "+s);
			
			System.out.println("-------------------------------------");
			
		    r.palindrome(str);    
		    
			System.out.println("-------------------------------------");
			
			String s3 = "statue of liberty";
			String s4 = "built to stay free";
			r.anagram(s3,s4); 
			
			System.out.println("-------------------------------------");
			
			String s5="The quick brown fox jumps over the lazy dog";
			r.panagram(s5);
			System.out.println("-------------------------------------");
		}

	}
	

