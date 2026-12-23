package com.has_a;

public class Employee {

	private String name;
	private double salary;
	private Login login;
	private Laptop laptop;
	
	public Employee(String name, double salary, Login login, Laptop laptop) {
		super();
		this.name = name;
		this.salary = salary;
		this.login = login;
		this.laptop = laptop;
	}
	public Employee() {
		super();
		// TODO Auto-generated constructor stub
	}
	public String getName() {
		return name;
	}
	public void setName(String name) {
		this.name = name;
	}
	public double getSalary() {
		return salary;
	}
	public void setSalary(double salary) {
		this.salary = salary;
	}
	public Login getLogin() {
		return login;
	}
	public void setLogin(Login login) {
		this.login = login;
	}
	
	public Laptop getLaptop() {
		return laptop;
	}
	public void setLaptop(Laptop laptop) {
		this.laptop = laptop;
	}
	@Override
	public String toString() {
		return "Employee [name=" + name + ", salary=" + salary + ", login=" + login + ", laptop=" + laptop + "]";
	}
	
	
	
	

	

}
	
	


