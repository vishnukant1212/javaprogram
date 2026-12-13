package com.method;

public class area {
	public void area_circle(int r) {
	 double result=3.14*r*r;
	 System.out.println("area of circle :"+result);
	}
	public void area_square(int r) {
		 double result=r*r;
		 System.out.println("area of square :"+result);
		}

public void area_rectangle(int a,int b) {
	 double result=a*b;
	 System.out.println("area of rectangle :"+result);
	}
public void area_triangle(int a,int b) {
	 double result=(a*b)/0.5;
	 System.out.println("area of triangle :"+result);
	}
}
