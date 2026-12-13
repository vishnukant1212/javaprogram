package com.tka.operator_2;

import java.util.Scanner;

public class order {
	
	public static void main(String[] args) {
		
		Scanner scanner=new Scanner(System.in);
		
		System.out.println("order by....");
		String food=scanner.next();
		
		System.out.println("order item...");
		String item=scanner.next();
		
		System.out.println("quantity...");
		double quantity=scanner.nextDouble();
		
		System.out.println("order price...");
		double price=scanner.nextDouble();
		
		System.out.println("order parcel..");
		String parcel=scanner.next();
		
		double total=price * quantity;
		System.out.println();
		
		double SGST=(total * 2.5)/100;
		double GST=(total * 2.5)/100;
		double parcel_charge=100;
		
		double total_bill=total-SGST-GST;
		System.out.println();
		
		double order_parcel=(total - parcel_charge);
		
		System.out.println("order by :"+ food);
		System.out.println("order item :"+item);
		System.out.println("quantity :"+quantity);
		System.out.println("order price :"+price+"/-");
		System.out.println("total order :"+total+"/-");
		
		System.out.println("final bill.... : "+total_bill+"/-" );
		System.out.println("final bill...."+total_bill+"/-");
	}

}
