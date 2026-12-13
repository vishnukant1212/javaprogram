package Test;

import java.util.Scanner;

public class circumference {
	public static void main(String[] args) {
		Scanner scanner=new Scanner(System.in);
		System.out.println("circumference of radius");
		float r=scanner.nextFloat();
		
		double result=2* 3.14* r;
		System.out.println("circumference :"+result);
	}


}
