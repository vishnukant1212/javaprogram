package com.array_3;

import java.util.Scanner;

public class Netflix {
	
	private static Scanner scanner=new Scanner(System.in);
	private int id;
    private String userName;
    private double subscription; 
    
    private static Netflix n[]=new Netflix[5];
	
	public int getId() {
		return id;
	}

	public void setId(int id) {
		this.id = id;
	}

	public String getName() {
		return userName;
	}

	public void setName(String name) {
		this.userName = name;
	}

	public double getSubscription() {
		return subscription;
	}

	public void setSubscription(double subscription) {
		this.subscription = subscription;
	}
    // parameterized constructor
	public Netflix(int id, String name, double subscription) {
		this.id = id;
		this.userName = name;
		this.subscription = subscription;
		
		 if (count < n.length) {
		        n[count] = this;
		        count++;
		    }
	}
	
    private static int count=0;
    
	public Netflix() {
		 if (count < n.length) {
		        n[count] = this;
		        count++;
		    }
	}

	public void acceptData() {
		System.out.println("Netflix Id -: ");
		setId(scanner.nextInt());
		System.out.println("Netflix user Name -: ");
		setName(scanner.next());
		System.out.println("Netflix subscription Price -: ");
		setSubscription(scanner.nextDouble());
	}
	
	public static void addToArray(int a[]) {
		
		for (int i = 0; i < a.length; i++) {
			n[i]=new Netflix();
			n[i].acceptData();
		}
	}
	public static void sortBySubscription() {
		System.out.println("==============Sort By Subscription============");
		for (int i = 0; i < n.length; i++) {
			for (int j =i+1; j < n.length; j++) {
				if(n[i].getSubscription() > n[j].getSubscription()) {
					Netflix temp=n[i];
					n[i]=n[j];
					n[j]=temp;
				}
			}
		}
	}
	public static void addCustomer() {
	    if (count < n.length) {
	        Netflix z1 = new Netflix(); // 
	        z1.acceptData();
	        System.out.println("Customer Added Successfully!");
	    } else {
	        System.out.println("Netflix Array is Full !!!");
	    }
	}
	public static void searchCustomer() {
		System.out.println("Customer search id -: ");
		int searchId=scanner.nextInt();
		
		boolean match=false;
		for (int i = 0; i < count; i++) {
			if(n[i].getId()==searchId) {
				System.out.println("Customer search of array");
				System.out.println(n[i]);
				match =true;
				break;
			}
		}
	    if(match==false) {
			System.out.println("Customer search Not found of Array");
		}
	}
	public static void updateCustomer() {
		System.out.println("Customer search id -: ");
		int searchId=scanner.nextInt();
		
		boolean match=false;
		
		for (int i = 0; i < count; i++) {
			if(n[i].getId()==searchId) {
				System.out.println("update Customer Details!!!");
				System.out.println(" 1.id\n 2.userName\n 3.subscription price");
				
				System.out.print("update Customer information in user choice -: ");
				int ch=scanner.nextInt();
				switch(ch) {
				case 1:
					System.out.print("user new Id -: ");
					n[i].setId(scanner.nextInt());
					break;
					
				case 2:
					System.out.print("Enter new user name -: ");
					n[i].setName(scanner.next());
					break;
					
				case 3:
					System.out.print("new subscription price -: ");
					n[i].setSubscription(scanner.nextDouble());
					break;
				default:
					System.out.println("Invalid choice !!!");
					break;
		
				}
				System.out.println("Customer Updated Successfully!");
				match=true;
				break;
			}
		}
		if(match==false) {
			System.out.println("Customer not found of Array !!!");
		}
	}
	public static void deleteCustomer() {
		System.out.println("Customer Netflix id to delete -: ");
		int delete=scanner.nextInt();

		for (int i = 0; i < count; i++) {
			if(n[i].getId()==delete) {
				n[i]=n[count-1];
				count--;
				 System.out.println("Customer Deleted Successfully!");
				 return;
			}
		}
		System.out.println("Customer Not Found !!!");
	
	}
	public static void allShowData() {
		if(count==0) {
			System.out.println("Customer not available !!!");
		}
		else {
			for (int i = 0; i < count; i++) {
				System.out.println(n[i]);
			}
		}
	}
	public static void options(int ch) {
		
		switch(ch) {
		case 1:
			addCustomer();
			break;
		case 2:
			searchCustomer();
			break;
		case 3:
			updateCustomer();
			break;
		case 4: 
			deleteCustomer();
			break;
		case 5:
			allShowData();
			break;
		default:
			System.out.println("Invalid case !!!");
			break;
		}
	}
	public static void show(int a[]) {
		
		for (int i = 0; i < a.length; i++) {
//			n[i].toString();
			System.out.println(n[i]);// automatically call toString
		}
	}
    
	@Override
	public String toString() {
		return "Netflix Customer [id= " + id + ", userName= " + userName + ", subscription= " + subscription + "]";
	}

}
