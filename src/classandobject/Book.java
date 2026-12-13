package classandobject;

import java.util.Scanner;

public class Book {
	
	private String  Bookname;
	private String Author_name;
	private double price;
	private double quantity;
	private double total;
	
	public void setBookname(String b) {
		Bookname=b;
	}
	public String getBookname() {
		return Bookname;
	}
	public void setAuthor_name(String a) {
		Author_name=a;
	}
	public String getAuthor_name() {
		return Author_name;
	}
	public void setPrice(double p) {
		price=p;
	}
	public double getPrice() {
		return price;
	}
	public void setQuantity(double q) {
		quantity=q;
	}
	public double getQuantity() {
		return quantity;
	}
	public void setTotal(double t) {
		total=t;
	}
	public double getTotal() {
		return total;
	}
	private void calTotal() {
		 setTotal(getPrice()*getQuantity());
	}
	
	
	public void acceptBookData() {
		Scanner scanner=new Scanner(System.in);
		System.out.println("Enter Bookname -:");
		setBookname(scanner.next());
		System.out.println("Enter Author_name -:");
		setAuthor_name(scanner.next());
		System.out.println("Enter Price -:");
		setPrice(scanner.nextDouble());
		System.out.println("Enter Quantity -:");
		setQuantity(scanner.nextDouble());
		
	}
	public void showBooktData() {
		System.out.println("----------------------------");
		calTotal();
		System.out.println("Bill Invoice");
		System.out.println("");
		
		System.out.println("Book name -:"+getBookname());
		System.out.println("Author_name-:"+getAuthor_name());
		System.out.println("Book price  -:"+getPrice());
		System.out.println("Book Quantity -:"+getQuantity());
		System.out.println("Book Total Price-:"+getTotal());
		
		System.out.println("----------------------------");
		
	}



}


