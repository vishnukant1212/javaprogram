package com.constructor;

import java.util.Scanner;

public class Book {
	Scanner scanner=new Scanner(System.in);
	
	 private String name;
	    private double price;
	    private String author;
	    private int quantity;

	    // parameterized constructor
	    public Book(String name, String author, double price, int quantity) {
	        setName(name);
	        setAuthor(author);
	        setPrice(price);
	        setQuantity(quantity);
	        displayDetails();
	    }

	    // non-parameterized constructor
	    public Book() {
	        acceptBookInfo();
	        displayDetails();
	    }

	    public void setName(String n) { name = n; }
	    public String getName() { return name; }

	    public void setAuthor(String a) { author = a; }
	    public String getAuthor() { return author; }

	    public void setPrice(double p) { price = p; }
	    public double getPrice() { return price; }

	    public void setQuantity(int q) { quantity = q; }
	    public int getQuantity() { return quantity; }

	    public void acceptBookInfo() {
	        System.out.print("Book Name : ");
	        setName(scanner.nextLine());

	        System.out.print("Book Author name : ");
	        setAuthor(scanner.nextLine());

	        System.out.print("Book Price : ");
	        setPrice(scanner.nextDouble());

	        System.out.print("Book quantity : ");
	        setQuantity(scanner.nextInt());
	    }

	    public void displayDetails() {
	        System.out.println("===================================");
	        System.out.println("Book Name          : " + getName());
	        System.out.println("Book Author name   : " + getAuthor());
	        System.out.println("Book Price         : " + getPrice());
	        System.out.println("Book Quantity      : " + getQuantity());
	        System.out.println("===================================");
	    }
	}


