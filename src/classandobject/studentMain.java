package classandobject;

public class studentMain {
	public static void main(String[] args) {
		Studentclass student=new Studentclass();
		student.StudentInfoAccept();
		student.DisplayStudentInfo();
		System.out.println();
		
		student.name="Vishnu";
		student.age=22;
		
		System.out.println("student Name :"+student.name);
		System.out.println("student age :"+student.age);
		
		
	}

}
