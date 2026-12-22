package com.inheritance_1;

import java.util.Scanner;

public class Person {
	private static Scanner scanner=new Scanner(System.in);
	private String Name;
	public String getName() {
		return Name;
	}
	public void setName(String name) {
		this.Name = name;
	}
	public void personData() {
		System.out.println("Person Name -:");
		setName(scanner.nextLine());
		
	}
	
	

}
