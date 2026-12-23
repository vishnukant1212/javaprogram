package com.has_a;

public class EmployeeMain {
	public static void main(String[] args) {
		Login login = new Login("Biradar_user", 1234);
		Laptop laptop=new Laptop("Window",15);
        Employee employee = new Employee("Biradar", 45000, login,laptop);
        System.out.println(employee);
    
	}
}
