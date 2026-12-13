package array;

import java.util.Scanner;

public class EvenCount {
    Scanner scanner = new Scanner(System.in);

    public void accept(int a[]) {
        System.out.println("Enter array elements -: ");
        for (int i = 0; i < a.length; i++) {
            a[i] = scanner.nextInt();
        }
    }
    public boolean isEven(int num) {
        return num % 2 == 0;
    }
    public void display(int a[]) {
        System.out.println("Even array elements are -: ");
        for (int i = 0; i < a.length; i++) {
            if (isEven(a[i])) {
                System.out.print(a[i] + " ");
            }
        }
        System.out.println();
    }
    public int count(int c[]) {
        int count = 0;
        for (int i = 0; i < c.length; i++) {
            if (isEven(c[i])) {
                count++;
            }
        }
        return count;
    }
    public void square(int d[]) {
       int r=1;
       for (int i=0; i < d.length;i++) {
    	   r=d[i]*d[i];
    	   System.out.println(d[i]+" square"+"= "+r);
       }
    }
    public void reverse(int f[]) {
    	System.out.println("revrese order -: ");
    	for (int i=f.length-1;i>=0;i--) {
    		System.out.println(f[i]+" ");
    	}
    }
    
    public void max(int g[]) {
     int max=g[0];
     for (int i=0; i < g.length;i++) {
    	 max=Math.max(max, g[i]);
     }
     System.out.println("max array element -:"+max);
    }
    public int min(int h[]) {
        int min=h[0];
        for (int i=0; i < h.length;i++) {
       	 min=Math.min(min, h[i]);
        }
        System.out.println("min array element -:"+min);
		return min;
       }
   
    		}
    	
    


