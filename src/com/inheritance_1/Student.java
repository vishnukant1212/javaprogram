package com.inheritance_1;

import java.util.Scanner;

public class Student {
	private static  Scanner scanner=new Scanner(System.in);
	private String course;
	public String getcourse() {
		
		return course;
	}
	public void setCourse(String course) {
		this.course = course;
	}
	public Student() {
		super();
	}
	public void Studentdata() {
		System.out.println("Student course -: ");
		setCourse(scanner.nextLine());
	}
	
}
