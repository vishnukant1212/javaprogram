package com.method_1;

import java.util.Scanner;

public class MyTask {
	Scanner scanner=new Scanner(System.in);
	public int square(int a) {
	 int c=a*a;
	 return c;
	}
	public int cube(int a) {
		int c=a*a*a;
		return c;
	}
 public static int sumofdigit(int a) {
	 int sum=0;
	 while(a>0) {
		 int digit=a%10;
		 sum=sum+digit;
		 a=a/10;
	 }
	 return sum;
 }
 public static int mulofdigit(int a,int b) {
	 int mul=1;
	for(int i=a;i<=b;i++) {
		 mul=mul*i;
	 }
	 return mul;
 }
 public static  int powerofNumber(int base,int power) {
	 int result=1;
	 for(int i=1;i<=power;i++) {
		 result=result*base;
	 }
	 return result;
 }
 public static int countofdigit(int y) {
	 int count=0;
	 
	 while(y>0) {
		 int b=y%10;
		 count++;
		 y/=10;
	 }
	 return count;
 }
 


public static void checkArmstrongnumber(int y) {

    int t = y;
    int count = countofdigit(y);

    int n = 0, total = 0;

    while (y > 0) {

        n = y % 10;

        total = total + powerofNumber(n, count);

        y = y / 10;
    }

    if (total == t)
        System.out.println(t + " is armstrong number");
    else
        System.out.println(t + " is not armstrong number");
   
}

}

	 
		 
		 
		 
		 
	 
 
	 
 
 
 
 
	 
	 
 

