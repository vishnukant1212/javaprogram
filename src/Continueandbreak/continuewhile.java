package Continueandbreak;

public class continuewhile {
	public static void main(String[] args) {
		int i=1;
		
		while(i<=50) {
			i++;
			if(i%5==0)
				continue;
			System.out.println(i);
			
		}
	}

}
