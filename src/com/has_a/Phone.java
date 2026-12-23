package com.has_a;

import java.util.Scanner;

public class Phone {
	protected static Scanner scanner=new Scanner(System.in);

	private String simName;
	private double battery;
	
	public Phone(String simName, double battery) {
		super();
		this.simName = simName;
		this.battery = battery;
	}

	public Phone() {
		super();
	}

	public String getSimName() {
		return simName;
	}

	public void setSimName(String simName) {
		this.simName = simName;
	}

	public double getBattery() {
		return battery;
	}

	public void setBattery(double battery) {
		this.battery = battery;
	}
	public void acceptPhoneDetails() {
		System.out.println("Enter phone Sim Name -:");
		setSimName(scanner.nextLine());
		System.out.println("Phone battery backup -: ");
		setBattery(scanner.nextDouble());
	}

	@Override
	public String toString() {
		return "Phone [simName=" + simName + ", battery=" + battery + "]";
	}
	
	
	
	
	

}
