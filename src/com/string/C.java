package com.string;

public class C {
	public static void main(String[] args) {
		String s1="Java Is A Object Oriented Programming Language";
		
		int index=s1.indexOf('A');
		System.out.println(index);
		index=s1.indexOf('a',5);
		System.out.println(index);
		index=s1.lastIndexOf('a');
		System.out.println(index);
		index=s1.indexOf("gram");
		System.out.println(index);
		index=s1.lastIndexOf("ed",504);
		System.out.println(index);
	}

}
