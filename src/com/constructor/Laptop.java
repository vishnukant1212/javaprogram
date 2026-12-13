package com.constructor;

import java.util.Scanner;

public class Laptop {
	Scanner scanner=new Scanner(System.in);
	private String name;
	private double price;
	private int quantity;
	private String version;
	private int Ram;
	private int Rom;
	
	public Laptop() {
		acceptLaptopDetails();
		displayLaptopDetails();
		
	
	}
	
	public void setName(String n) { name=n; }
	public String getName() { return name; }
	
	public void setPrice(double p) { price=p; }
	public double getName(String n) { return price; }
	
	public void setQuantity(int q) { quantity=q; }
	public int getQuantity() { return quantity; }
	
	public void setVersion(String v) { version=v; }
	public String getVersion() { return version; }
	
	public void setRam(int r) { Ram=r; }
	public int getRam() { return Ram; }
	
	public void setRom(int r) { Rom=r; }
	public int getRom() { return Rom; }
	
	public void acceptLaptopDetails() {
		System.out.println("Laptop name : ");
		setName(scanner.next());
		System.out.println("laptop_price : ");
		setPrice(scanner.nextDouble());
		System.out.println("Version : ");
		setVersion(scanner.next());
		System.out.println("RAM : ");
		setRam(scanner.nextInt());
		System.out.println("ROM : ");
		setRom(scanner.nextInt());
		System.out.println("laptop_quantity : ");
		setQuantity(scanner.nextInt());
		
	}
	
	
	public void displayLaptopDetails() {
		System.out.println("===================================");
		System.out.println("Laptop name     : "+name);
		System.out.println("laptop_price    : "+price);
		System.out.println("Version         : "+version);
		System.out.println("RAM             : "+Ram);
		System.out.println("ROM             : "+Rom);
		System.out.println("laptop_quantity : "+quantity);
		System.out.println("===================================");
	}
	

	

	

}
