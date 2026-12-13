package com.method_1;

public class prime {

public void checkPrimeNumber(int y) {

    int count = 0;

    for (int i = 1; i <= y; i++) {

        if (y % i == 0) {
            count++;
        }
    }

    if (count == 2)
        System.out.println(y + " is Prime Number");
    else
        System.out.println(y + " is not Prime Number");
}



}
