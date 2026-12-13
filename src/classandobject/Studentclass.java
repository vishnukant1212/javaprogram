package classandobject;

import java.util.Scanner;

public class Studentclass {
	Scanner scanner=new Scanner(System.in);
	
	String name;
	int age;
	
	public void StudentInfoAccept() {
		System.out.println("Student Name..");
		name=scanner.next();
		System.out.println("Student age..");
		
		
		age=scanner.nextInt();
	}
	public void DisplayStudentInfo() {
		System.out.println("Student Name  : "+name);
		System.out.println("Student age  :"+age);
	}
	

}
