package test1;

import java.util.Scanner;

public class factor_sum {
public static void main(String[] args) {
	Scanner scanner=new Scanner(System.in);
	System.out.println("Enter the numbers..");
	int a=scanner.nextInt();
	
	int sum=0;
	for (int i=1;i<=a;i++) {
		if(a % i==0)
			sum=i+sum;
		
		
	}
	System.out.println("factor so sum.."+sum);
	scanner.close();
}
}
