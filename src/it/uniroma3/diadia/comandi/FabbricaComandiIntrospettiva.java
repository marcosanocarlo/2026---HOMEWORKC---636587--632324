package it.uniroma3.diadia.comandi;

import java.util.Scanner;

public class FabbricaComandiIntrospettiva implements FabbricaDiComandi{
	
	@Override
	public Comando costruisciComando(String istruzione) {
		Scanner scannerDiParole = new Scanner(istruzione);
		String nomeComando = null;
		String parametro = null;
		Comando comando = null;
		
		// 1. Leggiamo il comando e il parametro
		if(scannerDiParole.hasNext()) {
			nomeComando = scannerDiParole.next();
		}
		if(scannerDiParole.hasNext()) {
			parametro = scannerDiParole.next();
		}
		scannerDiParole.close();
		
		// Se l'utente ha premuto solo INVIO senza scrivere nulla
		if(nomeComando == null) {
			return new ComandoNonValido();
		}
		
		try {
			// 2. Costruiamo il nome della classe in modo dinamico!
						// Es. se nomeComando è "vai", diventa "it.uniroma3.diadia.comandi.ComandoVai"
			String nomeClasse = "it.uniroma3.diadia.comandi.Comando";
			nomeClasse += Character.toUpperCase(nomeComando.charAt(0)); // Iniziale maiuscola ('V')
			nomeClasse += nomeComando.substring(1); // Resto della parola ("ai")
			
			// 3. LA MAGIA DELL'INTROSPEZIONE: chiediamo a Java di caricare e istanziare la classe
			comando = (Comando) Class.forName(nomeClasse).getDeclaredConstructor().newInstance();
			
			// 4. Impostiamo l'eventuale parametro (es. "nord")
			comando.setParametro(parametro);
			
		} catch (Exception e) {
			// Se Java non trova la classe (es. comando "vola" -> classe ComandoVola inesistente), 
						// lancia un'eccezione che noi catturiamo qui, restituendo un ComandoNonValido.
			comando = new ComandoNonValido();
			comando.setParametro("Comando inesistente");
		}
		return comando;
	}
}
