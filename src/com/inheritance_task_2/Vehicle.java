package com.inheritance_task_2;

import java.util.Scanner;

public class Vehicle {
	protected static Scanner scanner = new Scanner(System.in);
	private String brand;
	private String model;
	private int speed;

	public Vehicle(String b, String m, int s) {
		super();
		brand = b;
		model = m;
		speed = s;
	}

	public Vehicle() {
		super();
	}

	public String getBrand() {
		return brand;
	}

	public void setBrand(String b) {
		brand = b;
	}

	public String getModel() {
		return model;
	}

	public void setModel(String m) {
		model = m;
	}

	public int getSpeed() {
		return speed;
	}

	public void setSpeed(int s) {
		speed = s;
	}

	public void acceptVehicleDetails() {
		System.out.println("Vehicle Brand -: ");
		setBrand(scanner.nextLine());
		System.out.println("Vehicle Model -: ");
		setModel(scanner.nextLine());
		System.out.println("Vehicle Speed -: ");
		setSpeed(scanner.nextInt());
		scanner.nextLine();
	}

	public String toString() {
		return "Vehicle [brand=" + brand + ", model=" + model + ", speed=" + speed + "]";
	}
}

class Car extends Vehicle {
	private int sets;

	public Car(String b, String m, int s, int st) {
		super(b, m, s);
		sets = st;
	}

	public Car() {
		super();
	}

	public int getSets() {
		return sets;
	}

	public void setSets(int st) {
		sets = st;
	}

	public void acceptCarDetails() {
		super.acceptVehicleDetails();
		System.out.println("Enter Car Sets -: ");
		setSets(scanner.nextInt());
		scanner.nextLine(); 
	}

	public String toString() {
		return super.toString() + " Car [sets=" + sets + "]";
	}
}

class Truck extends Vehicle {
	private double loadCapacity;

	public Truck(String b, String m, int s, double lc) {
		super(b, m, s);
		loadCapacity = lc;
	}

	public Truck() {
		super();
	}

	public double getLoadCapacity() {
		return loadCapacity;
	}

	public void setLoadCapacity(double lc) {
		loadCapacity = lc;
	}

	public void acceptTruckDetails() {
		System.out.println("Accept Truck Details :- ");
		super.acceptVehicleDetails();
		System.out.println("Truck load Capacity -: ");
		setLoadCapacity(scanner.nextDouble());
		scanner.nextLine(); 
	}

	public String toString() {
		System.out.println("-------------------------------Truck Details------------------------------");
		return super.toString() + " Truck [loadCapacity=" + loadCapacity + "]";
		
	}
}

class Bike extends Vehicle {
	private int engineCC;

	public Bike(String b, String m, int s, int cc) {
		super(b, m, s);
		engineCC = cc;
	}

	public Bike() {
		super();
	}

	public int getEngineCC() {
		return engineCC;
	}

	public void setEngineCC(int cc) {
		engineCC = cc;
	}

	public void acceptBikeDetails() {
		super.acceptVehicleDetails();
		System.out.println("Enter Bike Engine CC -: ");
		setEngineCC(scanner.nextInt());
		scanner.nextLine(); 
	}

	public String toString() {
		return super.toString() + " Bike [engineCC=" + engineCC + "]";
	}
}

class AutoRikshaw extends Vehicle {
	private int passengerCapacity;

	public AutoRikshaw(String b, String m, int s, int pc) {
		super(b, m, s);
		passengerCapacity = pc;
	}

	public AutoRikshaw() {
		super();
	}

	public int getPassengerCapacity() {
		return passengerCapacity;
	}

	public void setPassengerCapacity(int pc) {
		passengerCapacity = pc;
	}

	public void acceptAutoRikshaw() {
		super.acceptVehicleDetails();
		System.out.println("Auto Rikshaw passenger Capacity -: ");
		setPassengerCapacity(scanner.nextInt());
		scanner.nextLine(); 
	}

	public String toString() {
		return super.toString() + " AutoRikshaw [passengerCapacity=" + passengerCapacity + "]";
	}
}

class ElectricalCar extends Car {
	private int batteryRange;

	public ElectricalCar(String b, String m, int s, int st, int br) {
		super(b, m, s, st);
		batteryRange = br;
	}

	public ElectricalCar() {
		super();
	}

	public int getBatteryRange() {
		return batteryRange;
	}

	public void setBatteryRange(int br) {
		batteryRange = br;
	}

	public void acceptElectricalCarDetails() {
		System.out.println("Accept Electrical Car Details :- ");
		super.acceptCarDetails();
		System.out.println("Car battery range -: ");
		setBatteryRange(scanner.nextInt());
		scanner.nextLine(); 
	}

	public String toString() {
		System.out.println("----------------------------Electrical Car Details-----------------------");
		return super.toString() + " ElectricalCar [batteryRange=" + batteryRange + "]";
	}
}

class ElectricalBike extends Bike {
	private int batteryRange;

	public ElectricalBike(String b, String m, int s, int cc, int br) {
		super(b, m, s, cc);
		batteryRange = br;
	}

	public ElectricalBike() {
		super();
	}

	public int getBatteryRange() {
		return batteryRange;
	}

	public void setBatteryRange(int br) {
		batteryRange = br;
	}

	public void acceptElectricalBikeDeatils() {
		System.out.println("Accept Electrical Bike Deatils :- ");
		super.acceptBikeDetails();
		System.out.println("Enter Bike Battery Range -: ");
		setBatteryRange(scanner.nextInt());
		scanner.nextLine();
	}

	public String toString() {
		System.out.println("-----------------------------Electrical Bike Deatils----------------------------");
		return super.toString() + " ElectricalBike [batteryRange=" + batteryRange + "]";
	}
}

class ElectricalAutoRikshaw extends AutoRikshaw {
	private int batteryRange;

	public ElectricalAutoRikshaw(String b, String m, int s, int pc, int br) {
		super(b, m, s, pc);
		batteryRange = br;
	}

	public ElectricalAutoRikshaw() {
		super();
	}

	public int getBatteryRange() {
		return batteryRange;
	}

	public void setBatteryRange(int br) {
		batteryRange = br;
	}

	public void acceptElectricalAutoRikshawDetails() {
		System.out.println("Accept Electrical Auto-Rikshaw Details :-");
		super.acceptAutoRikshaw();
		System.out.println("Enter battery range in Electrical Auto Rikshaw -: ");
		setBatteryRange(scanner.nextInt());
		scanner.nextLine(); 
	}

	public String toString() {
		System.out.println("-------------------------Electrical Auto-Rikshaw Details---------------------");
		return super.toString() + " ElectricalAutoRikshaw [batteryRange=" + batteryRange + "]";
	}
}