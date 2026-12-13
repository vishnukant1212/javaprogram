package test1;

public class print_series {
public static void main(String[] args) {



        int a = 2, b = 4;

        for (int i = 1; i <= 14; i++) {

            if (i % 2 != 0) {
                System.out.print(i + " ");
            } else {
                System.out.print(a + " ");

                int c = a + b;
                a = b;
                b = c;
            }
        }
    }


}

