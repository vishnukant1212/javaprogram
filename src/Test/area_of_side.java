package Test;

import java.util.Scanner;

public class area_of_side {
	public static void main(String[] args) {
		Scanner scanner=new Scanner(System.in);
		System.out.println("enter the area of side");
		int side=scanner.nextInt();
		
		double result=4*side;
		System.out.println("area of square :"+result);;
	}

}
