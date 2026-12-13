package com.tka.loop_1;

public class count {
	public static void main(String[] args) {
		int count =0;
		
		for (int i =101; i<201;i++) {
			if(i % 2 ==0) {
				count++;
			}
		}
		
		System.out.println("Even number count"+count);
	}

}
