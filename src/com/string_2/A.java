package com.string_2;

public class A {
	private static final char[] StringBuffer = null;

	public static void main(String[] args) {
		StringBuilder stringbuilder;
		StringBuffer stringBuffer;
		
		String string=new String("Orange is a fruit.");
		StringBuffer stringBuffer2=new StringBuffer(string);
		//System.out.println(stringBuffer2);
		//stringBuffer2.append(33.11);
	//	stringBuffer2.setCharAt(5, 'T');
		//stringBuffer2.reverse();
		//stringBuffer2.delete(5, 8);
		stringBuffer2.replace(5, 8, "mango");
		System.out.println(stringBuffer2);
	}

}
