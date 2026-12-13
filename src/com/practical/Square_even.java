package com.practical;

import java.util.Scanner;

public class Square_even {
public static void main(String[] args) {
	
	Scanner scanner=new Scanner(System.in);
	
	System.out.println("Enter the number...");
	int no=scanner.nextInt();
	
	while(no>0) {
		int digit=no%10;
		if(digit!=0) {
			 if(digit%2==0) {
					int square=digit*digit;
					System.out.println(digit+" square of even digit : "+square);
					System.out.println();
				}
		}
		    
		no=no/10;
	}
	scanner.close();
}


}

