
package com.inheritance_2;

import java.util.Scanner;

public class Diesel extends Fuel {

    private static Scanner scanner = new Scanner(System.in);

    private double price;

    public Diesel() {
        
    	super("Diesel");
    }

    public Diesel(double price) {
        
    	super("Diesel");
        this.price = price;
    }

    public double getPrice() {
        return price;
    }

    public void setPrice(double price) {
        this.price = price;
    }

    public void acceptDieselDetails() {

        acceptFuel();

        System.out.println("Diesel price:");
        setPrice(scanner.nextDouble());
    }

    @Override
    public String toString() {

        return super.toString() +
               "\nDiesel Price = " + price;
    }
}
