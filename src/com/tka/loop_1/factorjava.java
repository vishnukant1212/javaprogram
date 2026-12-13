package com.tka.loop_1;

public class factorjava {
public static void main(String[] args) {
	int num = 28;

    System.out.print(num + " - ");

    for (int i = 1; i <= 28; i++) {
        if (num % i == 0) {
            System.out.print(i + ",");
        }
    }
}
}
