package com.constructor;

import java.util.Scanner;

public class OperatingSystem {
	Scanner scanner=new Scanner(System.in);
private String operatingSystemName;
	
	public void setname(String n) {
		operatingSystemName=n;
	}
	String getname() {
		return operatingSystemName;
	}
	public OperatingSystem(String operatingSystemName) {
		setname(operatingSystemName);
		dispaly();
	}
	public  OperatingSystem() {
		accept();
		dispaly();
	}
	public void accept() {
		System.out.println("OperatingSystem name -: ");
		setname(scanner.next());
	}
	public void dispaly() {
		System.out.println("Operating System Name -: "+getname());
	}
	
}
	