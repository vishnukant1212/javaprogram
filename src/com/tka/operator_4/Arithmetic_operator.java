package com.tka.operator_4;

import java.util.Scanner;

public class Arithmetic_operator {
public static void main(String[] args) {
	
	Scanner scanner=new Scanner(System.in);
	System.out.println("1.Addition");
	System.out.println("2.Substraction");
	System.out.println("3.Multiplication");
	System.out.println("4.Division");
	System.out.println("5.Mod");
	System.out.println();
	
	System.out.println("Enter your choice");
	int choice=scanner.nextInt();
	
	System.out.println("Enter the two Numbers...");
	int a=scanner.nextInt();
	int b=scanner.nextInt();
	
	switch(choice) {
	
	
	case 1:
		System.out.println("Addition of two Numbers :"+(a+b));
		break;
	case 2:
		System.out.println(" Substraction of two Numbers :"+(a-b));
		break;
	case 3:
		System.out.println("Multiplication  of two Numbers :"+(a*b));
		break;
	case 4:
		System.out.println("Division  of two Numbers :"+(a/b));
		break;
	case 5:
		System.out.println("Mod  of two Numbers :"+(a%b));
		break;
		default:
			System.out.println("invalid choice");
			break;
	}
	
}
}
