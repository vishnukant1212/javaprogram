package com.tka.operator_3;

import java.util.Scanner;

public class book {
	public static void main(String[] args) {
		
		Scanner scanner=new Scanner(System.in);
		
		String book_name;
		int book_quantity;
		double book_price;
		double book_total;
		
		System.out.println("Enter book name");
		book_name=scanner.next();
		
		System.out.println("Enter book price");
		book_price=scanner.nextDouble();
		
		System.out.println("Enter book quantity");
		book_quantity=scanner.nextInt();
		
		book_total=book_price * book_quantity;
		
		double discount;
		discount=(book_total * 10) /100;
		
		double total=book_total - discount;
		System.out.println();
		
	
		
		
		System.out.println("book name :"+book_name);
		System.out.println("book price :"+book_price +"/-");
		System.out.println("book quantity :"+book_quantity);
		System.out.println("book discount :"+discount+"/-");
		System.out.println("book total price:"+book_total +"/-");
		
		
		System.out.println("total amount :"+total +"/-");
		
	}

}
