package comtwodarray;

import java.util.Iterator;
import java.util.Scanner;

public class CountArray {
	private static Scanner scanner=new Scanner(System.in);
	
	public static void main(String[] args) {
		int a[]=new int[8];
		CountArray a1=new CountArray();
		
//		a1.accept(a);
//		a1.countEven(a);
		
		int y[]= {2,4,7,0,8,7};
//		a1.copyArray(y);
		a1.leftToRight(y);
		System.out.println();
		a1.rightToLeft(y);
	}
	
	public void accept(int a[]) {
		System.out.println("Enter array element -: ");
		for (int i = 0; i < a.length; i++) {
			a[i]=scanner.nextInt();
		}
	}
	public boolean isEven(int a) {
		return a%2==0;
	}
	public void countEven(int a[]) {
		int even=0;
		int odd=0;
		for (int i = 0; i < a.length; i++) {
			if(isEven(a[i])) 
				even++;			
			else 
				odd++;			
		}
		System.out.println("even count : "+even);
		System.out.println("odd count : "+odd);
		
	}
	
	public void copyArray(int b[]) {
		int z[]=new int[b.length];	
		for (int i = 0; i < z.length; i++) {
			z[i]=b[i];
		}
		System.out.println("Copy Array ");
		for (int i = 0; i < z.length; i++) {
			System.out.print(z[i]+" , ");
		}	
	}
	
	public void leftToRight(int a[]) {
		
		System.out.println("Left To Right -: ");
		for (int i : a) {
			System.out.print(i+" ");
			
		}
	}
	public void rightToLeft(int b[]) {
		System.out.println("Right to left -: ");
		for (int i =b.length-1;i>=0 ;i--) {
			System.out.print(b[i]+" ");
		}
	}
    
}
