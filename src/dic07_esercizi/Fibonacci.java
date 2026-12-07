package dic07_esercizi;
import java.util.ArrayList;

public class Fibonacci {
	
	public void mostraSequenza() {
		
		ArrayList<Integer> sequenza = new ArrayList<>();
		int base1 = 0, base2 = 1, risultato;
		
		sequenza.add(base1);
		sequenza.add(base2);
		
		while(base1+base2<100) {
			
			risultato = base1+base2;
			base1 = base2;
			base2 = risultato;
			sequenza.add(risultato);
			
		}
		
		System.out.println(sequenza);
		
	}

}
