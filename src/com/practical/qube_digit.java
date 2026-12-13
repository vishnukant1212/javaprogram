package com.practical;

import java.util.Scanner;

public class qube_digit {
	public static void main(String[] args) {
Scanner scanner=new Scanner(System.in);
		
		System.out.println("Enter the value..");
		int no=scanner.nextInt();
				
				int a=0;
				while(no>0) {
					a=no%10;
					int result=a*a*a;
					
					System.out.println(result);
					no/=10;
				}
					}



	}


