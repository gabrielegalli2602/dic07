package dic07_esercizi;

public class TavolaPitagorica {

	public static void main(String[] args) {
		
		for (int i=1; i<=10; i++) {
			for (int j=1; j<=10; j++) {
				int prodotto = i*j;
				int cifre = 0;
				int numero = prodotto;
				
				do {
					cifre++;
					numero /= 10;
					
				} while (numero!=0);
				
				if (cifre == 1) {
					System.out.print("   "+i*j);
				}	else if (cifre == 2) {
						System.out.print("  "+i*j);
					}	else {
						System.out.print(" "+i*j);
						}
			}
			System.out.println();
		}

	}

}
