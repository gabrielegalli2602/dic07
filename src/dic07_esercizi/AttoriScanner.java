package dic07_esercizi;
import java.util.ArrayList;
import java.util.Scanner;

public class AttoriScanner {
	
	ArrayList<String> attori = new ArrayList<String>();

	public void aggiungiAttore() {
		Scanner input = new Scanner(System.in);
		System.out.println("Scrivi il nome di un attore da inserire nelle lista: (inserendo 'stop' concluderai il caricamento)");
		String attore = input.nextLine();
		
		while (!attore.equals("stop")) {
			
			attori.add(attore);
			attore=input.nextLine();
			
		} 
		
		input.close();
		
	}
	
	public void stampaLista() {
		
		System.out.println();
		System.out.println("Lista attori:");
		
		for (String attore : attori) {
			System.out.println(attore);
		}
	}
	
}
