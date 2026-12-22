package com.inheritance_2;

import java.util.Scanner;

public class Fuel {
	private static Scanner scanner=new Scanner(System.in);
	
	protected String fuelType;

	public Fuel(String fuelType) {
		super();
		this.fuelType = fuelType;
	}

	public String getFuelType() {
		return fuelType;
	}

	public void setFuelType(String fuelType) {
		this.fuelType = fuelType;
	}
	public void acceptFuel() {
		System.out.println("Fuel type -: ");
		setFuelType(scanner.nextLine());
	}

	@Override
	public String toString() {
		return "Fuel [fuelType=" + fuelType + "]";
	}

}