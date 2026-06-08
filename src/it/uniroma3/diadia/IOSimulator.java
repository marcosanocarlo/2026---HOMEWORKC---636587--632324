package it.uniroma3.diadia;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class IOSimulator implements IO{
	
	private List<String> comandiLetti;
	private int indiceComandiLetti;
	
	private List<String> messaggiStampati;
	// Non serve più l'indice dei messaggi stampati, la lista fa da sola!
	
	// Mappa che associa l'indice del comando (turno) alla lista di messaggi prodotti
	private Map<Integer, List<String>> messaggiPerTurno;
	
	
	public IOSimulator(String[] comandiDaLeggere) {
		// Trasforma l'array in una List dinamica!
		this.comandiLetti = Arrays.asList(comandiDaLeggere);
		this.indiceComandiLetti = 0;
		
		this.messaggiStampati = new ArrayList<>();
		
		this.messaggiPerTurno = new HashMap<>();
		// Inizializziamo il turno 0 (i messaggi iniziali prima del primo comando)
		this.messaggiPerTurno.put(0, new ArrayList<>());
	}
	
	

	@Override
	public void mostraMessaggio(String messaggio) {
		// 1. Lo salviamo nella lista generale per i test
		this.messaggiStampati.add(messaggio);
		
		// 2. Lo salviamo nel turno corrente (per la richiesta teorica del prof)
		this.messaggiPerTurno.get(this.indiceComandiLetti).add(messaggio);
	}

	@Override
	public String leggiRiga() {
		
		if(this.indiceComandiLetti < this.comandiLetti.size()) {
			String riga = this.comandiLetti.get(this.indiceComandiLetti);
			this.indiceComandiLetti++;
			
			// Prepariamo il "cassetto" per i messaggi del prossimo turno
			this.messaggiPerTurno.put(this.indiceComandiLetti, new ArrayList<>());
			
			return riga;
		}else
			return "Fine";	
	}
	
	
	public List<String> getMessaggiStampati(){
		return this.messaggiStampati;
	}
	
	public List<String> getMessaggiDelTurno(int numeroTurno){
		return this.messaggiPerTurno.get(numeroTurno);
	}
	
	public boolean hasMessaggio(String stringaCercata) {
		
		for(String messaggio: this.messaggiStampati) {
			if(messaggio.contains(stringaCercata)) {
				return true;
			}
		}
		
		return false;
	}
	
	public String toString() {
		StringBuilder stringa = new StringBuilder();
		
		stringa.append("Questa stringa serve solo per prova: ");
		for(String msg: this.messaggiStampati) {
			stringa.append(msg).append("\n");
		}
		
		return stringa.toString();
	}

}
