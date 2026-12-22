
package com.inheritance_2;

import java.util.Scanner;

public class Petrol extends Fuel {

    private static Scanner scanner = new Scanner(System.in);

    private double price;

    public Petrol(double price) {
        super("Petrol");
        this.price = price;
    }

    public Petrol() {
        super("Petrol");
    }

    public double getPrice() {
        return price;
    }

    public void setPrice(double price) {
        this.price = price;
    }

    public void acceptPetrolDetails() {

        acceptFuel();

        System.out.println("Petrol Price:");
        setPrice(scanner.nextDouble());
        scanner.nextLine();
    }

    @Override
    public String toString() {

        return super.toString() +
               "\nPetrol Price = " + price;
    }
}


