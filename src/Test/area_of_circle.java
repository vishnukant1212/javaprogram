package Test;

import java.util.Scanner;

public class area_of_circle {
	public static void main(String[] args) {
		Scanner scanner=new Scanner(System.in);
		System.out.println("Enter circle radius :");
		float r=scanner.nextFloat();
		double result=3.14*r*r;
		System.out.println("Area of circlr :"+result);
	}

}
