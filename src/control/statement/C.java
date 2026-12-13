package control.statement;

import java.util.Scanner;

public class C {
	public static void main(String[] args) {
		
		Scanner scanner=new Scanner(System.in);
		System.out.println("enter your number...");
		int no=scanner.nextInt();
		
		System.out.println("numbers :-"+no);
		
		if(no % 3==0) {
			System.out.println("your no are divisuble by 3 :-"+no);
		}
		else {
			System.out.println("your no are not divisible by 3 :-+no");
		}
	}

}
