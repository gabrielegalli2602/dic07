package dic07_esercizi;

public class Fibonacci {
	
	public void mostraSequenza() {
		
		int base1 = 0, base2 = 1, risultato;
		
		System.out.print(base1+" "+base2+" ");
		
		while(base1+base2<100) {
			
			risultato = base1+base2;
			base1 = base2;
			base2 = risultato;
			System.out.print(risultato+" ");
			
		}
		
	}

}
