package test1;

public class fibonacci_series {
	public static void main(String[] args) {
		int n1=0,n2=1,n3=0;
		System.out.print(n1+" "+n2);
		for(int k=1;k<=10;k++) {
			n3=n1+n2;
			System.out.print(" "+n3);
			n1=n2;
			n2=n3;
		}
	}

}
