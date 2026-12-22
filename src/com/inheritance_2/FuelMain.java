package com.inheritance_2;

public class FuelMain {
	public static void main(String[] args) {
		Petrol petrol=new Petrol();
		petrol.acceptPetrolDetails();
		
		Diesel diesel=new Diesel();
		diesel.acceptDieselDetails();
		
		System.out.println(petrol);
		System.out.println(diesel);
	}

}
