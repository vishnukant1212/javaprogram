package control.statement;
import java.util.Scanner;
public class B {
	public static void main(String[] args) {
		
	Scanner scanner=new Scanner(System.in);
	
	System.out.println("Enter your numbers");
	int no=scanner.nextInt();
	System.out.println("numbers :- "+no);
	
	if(no %2==0) {
		System.out.println("number are even..."+no);
	}
	else {
		System.out.println("number are odd :- "+no);
	}

	}
}
