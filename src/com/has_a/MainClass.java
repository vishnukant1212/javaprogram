package com.has_a;

public class MainClass {
	public static void main(String[] args) {
//		Bricks bricks=new Bricks("Red Soil");
//		Building building=new Building(bricks);
//		System.out.println(building);
//		
//		System.out.println();
//		Bricks bricks2=new Bricks("cement");
//		Building building2=new Building(bricks2);
//		System.out.println(building);
		Lift lift=new Lift(12);
		Bricks bricks=new Bricks("red soil");
		Building building=new Building(bricks,lift);
		System.out.println(building);
	}

}
