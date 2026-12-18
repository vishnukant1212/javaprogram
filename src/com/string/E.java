package com.string;

public class E {
	public static void main(String[] args) {
		
		String z1="Orange is Color";
		System.out.println(z1);
		String z2=z1.replace('o', 'R');
		System.out.println(z2);
		boolean z3=z1.endsWith("or");
		System.out.println(z3);
		boolean z4=z1.startsWith("or");
		System.out.println(z4);
		
		String ss[]=z1.split(" ");
		for (String string : ss) {
			System.out.println(string);
		}
		System.out.println();
		
		String z5=z1.substring(3);
		System.out.println(z5);
		CharSequence z6=z1.subSequence(3, 10);
		System.out.println();
	}

}
