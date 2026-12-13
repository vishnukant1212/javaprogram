package com.practical;

import java.util.Scanner;

public class Multiplication_digit {
	public static void main(String[] args) {
		Scanner scanner=new Scanner(System.in);
		
System.out.println("Enter the value..");

int no = scanner.nextInt();

int a;
int result = 0;

while (no > 0) {
    a = no % 10;
    result = result * a;
    no /= 10;
}

System.out.println("mul of digits = " + result);
	}
	}


