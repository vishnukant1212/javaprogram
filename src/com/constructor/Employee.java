package com.constructor;

import java.util.Scanner;

public class Employee {
	Scanner scanner=new Scanner(System.in);
	private String empName;
	private int empId;
	private double salary;
	
	
	Employee( String empName,int empId,double salary){
		setEmpName(empName);
		setEmpId(empId);
		setSalary(salary);
		displayDetails();
	}
	
	public void setEmpName(String n) { 
		empName=n ; }
	public String getEmpName(){
		return empName ; 
    }
	
	public void setEmpId(int d) {
		empId=d ; 
	}
	public int getEmpId() { 
		return empId ; 
	}
	
	public void setSalary(double s) {
		salary=s ; 
	}
	public double getSalary() { 
		return salary ; 
	}
	
	
	
	public void acceptDetails() {
		
		System.out.print("Employee Name -: ");
		setEmpName(scanner.next());
		
		System.out.print("Employee Id -: ");
		setEmpId(scanner.nextInt());
		
		
		
		System.out.print("Employee Salary  -: ");
		setSalary(scanner.nextInt());
	}
	
	public void displayDetails() {
		System.out.println("------------------------------------");
		System.out.println("Employee Name -: "+getEmpName());
		System.out.println("Employee Id -: "+getEmpId());
		
		System.out.println("Employee Salary  -: "+salary);
		System.out.println("-------------------------------------");
	}

}
