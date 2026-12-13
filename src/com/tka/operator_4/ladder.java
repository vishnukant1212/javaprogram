package com.tka.operator_4;

public class ladder {
	public static void main(String[] args) {
		double per=75;
		if(per>=75)
			System.out.println("A1 Grade");
		else if(per>=65 && per<75)
			System.out.println("A2 Grade");
		else if(per>=55 && per<65)
			System.out.println("B1 Grade");
		else if(per>=45 && per<55)
			System.out.println("B2 Grade");
		else
			System.out.println("c Grade");
	}

}
