package control.statement;
import java.util.Scanner;

public class A {
public static void main(String[] args) {
		
		Scanner scanner=new Scanner(System.in);
		
		System.out.println("Enter your age...");
		int person=scanner.nextInt();
		
		if(person > 18)
		{
			System.out.println("person age your eligable for voting");
			System.out.println("vote");
		}
	}

}
