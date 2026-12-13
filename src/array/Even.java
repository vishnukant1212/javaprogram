package array;

import java.util.Scanner;

public class Even {
	int arr[]=new int [6];
	Scanner scanner=new Scanner(System.in);
	
	public void accept(int a[]) {
		System.out.println("Enter array element -: ");
		for (int i=0;i<a.length;i++) {
			a[i]=scanner.nextInt();
		}
	}
	public void display(int a[]) {
		System.out.println("Enter array element -: ");
		for (int i=0;i<a.length;i++) {
			if (a[i]%2==0) {
				System.out.println(a[i]+" ");
			}
		}
	}

}
