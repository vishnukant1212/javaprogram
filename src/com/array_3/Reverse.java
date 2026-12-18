package com.array_3;

import java.util.Arrays;

public class Reverse {

    public static void main(String[] args) {
    	
        int[] y = {3, 5, 4, 7, 6, 8, 1, 8};
        Reverse array = new Reverse();

        int[] reversed = array.reverse(y);
        System.out.println("Original array -: " + Arrays.toString(y));
        System.out.println("Reversed array -: " + Arrays.toString(reversed));
    }

    public int[] reverse(int[] a) {
        int[] rev = new int[a.length];
        for (int i = 0; i < a.length; i++) {
            rev[i] = a[a.length - 1 - i];
        }
        return rev;
    }
}


