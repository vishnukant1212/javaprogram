package Continueandbreak;

public class dowhilecontinue {
	public static void main(String[] args) {
		int i=0;
		do {
			i++;
			if(i%3==0)
				continue;
			System.out.println(i);
			
		}while(i<=30);
	}

}
