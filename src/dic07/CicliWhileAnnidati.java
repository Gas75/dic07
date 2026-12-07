package dic07;

import java.util.Scanner; // import necessario, Scanner non è in java.lang

public class CicliWhileAnnidati {
	// programma che chiede una parola all'utente e la indovina per tentativi
	public static void main(String[] args) {
		Scanner input = new Scanner(System.in);
		String indovina = "";
		long tentativi = 0; // conto i tentativi fatti dal programma
		char carattere; // variabile dove si memorizzeranno le lettere a comporre la parola di tentativo
		System.out.println("Scrivi una parola in maiuscolo e la indovinerò!"); // in maiuscolo per distinguerla da quella trovata dal programma
		String parola = input.nextLine(); // il programma acquisisce la parola da indovinare
		
		// ciclo esterno: ripete tutto se indovina è diverso da parola
		while (!indovina.equals(parola.toLowerCase())) { // toLowerCase() perché indovina costruirà parole in minuscolo
			indovina = ""; // resetto indovina
			
			// ciclo interno: ricostruisco indovina casualmente
			while (indovina.length() < parola.length()) { // finché indovina non è lunga quanto parola, non ha senso confrontarle
				carattere = (char)(Math.random()*26 + 97); // *26 amplifica il valore casuale da 0 a 25, +97 porta i valori da 97 a 122 (da 'a' a 'z'), (char) fa il casting dal codice ASCII sorteggiato al char da salvare
				indovina = indovina + carattere;
			}
			
			tentativi++; // incremento il contatore
		}
		
		System.out.println(indovina);
		System.out.println(parola + " trovata dopo " + tentativi + " tentativi!");
		input.close(); // terminato un programma che ricorre a Scanner, va chiusa l'istanza
		System.exit(0); // chiudo il programma liberando le risorse di memoria
	}

}