package pattern;

public class pattern_16 {
	public static void main(String[] args) {
	
		int n = 7;

        for (int i = 0; i < n; i++) {
            for (int j = 0; j < n; j++) {
            	
                System.out.print((j - i + n) % n + 1 + " ");
            }
            System.out.println();
        }
	}
}
        