package com.string;

public class D {
	public static void main(String[] args) {
		String s1="Java Is A Object Oriented Programming Language";
		System.out.println(s1);
		System.out.println(s1.length());
		String s2=s1.trim();
		System.out.println(s2);
		System.out.println(s2.length());
		System.out.println();
		String t1="Mango Is a Fruit";
		String t2="mango is a fruit";
		System.out.println(t1==t2);
		System.out.println(t1.equals(t2));
		System.out.println(t1.equalsIgnoreCase(t2));
		System.out.println();
		String c1="Orange";
		String c2=c1.concat("color");
		System.out.println(c2);
		System.out.println(c1+" fruit ");
		String c3=c1.concat(" Color");
		System.out.println(c3);
		
	}

}
