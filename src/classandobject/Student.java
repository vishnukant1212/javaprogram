package classandobject;

import java.util.Scanner;

public class Student {
	private int id;
	private String name;
	private int age;
	
	public void setId(int i) {
		id=i;
	}
	public int getId() {
		return id;
	}
	public void setName(String n) {
		name=n;
	}
	public String getName() {
		return name;
	}
	public void setAge(int a) {
		age=a;
	}
	public int getAge() {
		return age;
	}
	
	public void acceptStudentData() {
		Scanner scanner=new Scanner(System.in);
		System.out.println("Enter id -:");
		setId(scanner.nextInt());
		System.out.println("Enter Name -:");
		setName(scanner.next());
		System.out.println("Enter age -:");
		setAge(scanner.nextInt());
	}
	public void showStudentData() {
		System.out.println("----------------------------");
		System.out.println("Student Details");
		
		System.out.println("Student Id -:"+getId());
		System.out.println("Student Name-:"+getName());
		System.out.println("Student Age -:"+getAge());
		System.out.println("----------------------------");
		
	}



}
