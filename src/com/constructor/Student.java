package com.constructor;

import java.util.Scanner;

public class Student {
	
	private String name;
	
	public Student() {
		acceptStudentData();
		showStudentdata();
	}
	
	public void setName(String n) { name=n;}
	public String getName(){return name;}
	
	public void acceptStudentData() {
		Scanner scanner=new Scanner(System.in);
		System.out.println("Student Name -:");
		setName(scanner.next());
	}
	public void showStudentdata() {
		System.out.println("Student name -:"+getName());
	}

}
