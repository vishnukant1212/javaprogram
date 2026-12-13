package test1;

public class mul_odd {
	public static void main(String[] args) {
		int mul=1;
		for (int i=701;i>=501;i--) {
			if(i%2 !=0) {
				mul*=i;
			}
		}
		System.out.println("multiplication of odd numbers :"+mul);
	}

}
