package dic07;

import java.util.Scanner;

public class OroscopoCinese {
	// programma che determina il segno zodiacale cinese immettendo l'anno di nascita
	public static void main(String[] args) {
		int[] anni = {1936, 1948, 1960, 1972, 1984, 1996, 2008, 2020}; // array degli anni del Topo
		String[] segni = {"Topo", "Bufalo", "Tigre", "Coniglio", "Drago", "Serpente", "Cavallo", "Capra", "Scimmia", "Gallo", "Cane", "Maiale"}; // array dei segni zodiacali cinesi
		// ogni segno nell'array ha un indice pari agli anni di scostamento da quelli del segno del Topo
		// es.: Drago ha indice 4, e i suoi anni sono gli anni del Topo + 4
		String intro = "Il tuo segno cinese è: ";
		Scanner input = new Scanner(System.in);
		System.out.print("In che anno sei nato/a? ");
		int base = input.nextInt(); // nextInt() riceve la String di input e la converte in int
		
		// ciclo esterno di scansione dei segni (ovvero scansiona le righe della tabella del sito)
		ciclo: for (int indexSegno = 0; indexSegno < segni.length; indexSegno++) { // ciclo: label del ciclo esterno
			
			// ciclo interno di scansione degli anni (ovvero scansiona gli elementi di ogni riga della tabella del sito)
			for (int indexAnno = 0; indexAnno < anni.length; indexAnno++) {
				
				if (base == anni[indexAnno] + indexSegno) { // vedi commenti righe 10 e 11
					System.out.println(intro + segni[indexSegno]); // il contatore del ciclo esterno punta al segno giusto
					break ciclo; // dal ciclo interno posso stoppare il ciclo esterno se dotato di una label (ciclo)
				}
				
			}
			
		}
		
		input.close();
		System.exit(0);
	}

}
