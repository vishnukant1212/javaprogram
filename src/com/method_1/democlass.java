package com.method_1;

public class democlass {
	public static void main(String[] args) {
		MyTask a=new MyTask();
		   int r=a.square(4);
		   System.out.println("sqaure :"+r);
		   int d=a.cube(5);
		   System.out.println("cube :"+d);
		   
		   int x=MyTask.sumofdigit(1245);
		   System.out.println("sum of digit :"+x);
		   
		   int z=MyTask.mulofdigit(1, 5);
				   System.out.println("mul of digit :"+z);
				 
			int n=MyTask.powerofNumber(4, 5);
			System.out.println("power of digit :"+n);
			
			int j=MyTask.countofdigit(12345);
			System.out.println("count of digit :"+j);
			
			MyTask.checkArmstrongnumber(153);

				   
		
	}
	
	


  
}
	




