package com.inheritance_task_2;

public class VehicleMain {
	public static void main(String[] args) {
		ElectricalCar car = new ElectricalCar();
		car.acceptElectricalCarDetails();
		System.out.println(car);
		System.out.println("--------------------------------------------------------------------------");

		ElectricalBike bike = new ElectricalBike();
		bike.acceptElectricalBikeDeatils();
		System.out.println(bike);
		System.out.println("--------------------------------------------------------------------------");

		ElectricalAutoRikshaw eAuto = new ElectricalAutoRikshaw();
		eAuto.acceptElectricalAutoRikshawDetails();
		System.out.println(eAuto);
		System.out.println("--------------------------------------------------------------------------");

		Truck truck = new Truck();
		truck.acceptTruckDetails();
		System.out.println(truck);
		System.out.println("--------------------------------------------------------------------------");
	}
}


