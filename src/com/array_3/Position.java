package com.array_3;

import java.util.Scanner;

public class Position {
	
	private static Scanner scanner=new Scanner(System.in);
	
	public static void main(String[] args) {
		
		int arr[]=new int[7];
		
		Position p1=new Position();
		p1.accept(arr);
		
		System.out.println("Enter k position -: ");
		int k=scanner.nextInt();
		
		System.out.println("Array element position "+k+": ");
		p1.position(arr, k);
	}
	public void accept(int a[]) {
		System.out.println("Enter array element -: ");
		for (int i = 0; i < a.length; i++) {
			a[i]=scanner.nextInt();
		}
	}
	public  void position(int a[],int k) {
		int size=k-1;
		for (int i =size ; i < a.length; i++) {
			System.out.print(a[i]+ " ");
		}
		for (int i = 0; i <size; i++) {
			System.out.print(a[i]+" ");
		}
	}

}


