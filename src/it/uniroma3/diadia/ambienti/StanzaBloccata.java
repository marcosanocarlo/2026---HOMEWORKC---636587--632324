package it.uniroma3.diadia.ambienti;

import it.uniroma3.diadia.attrezzi.Attrezzo;

public class StanzaBloccata extends Stanza{
	
	private Direzione direzione;
	private String attrezzoSbloccaDirezione;
	
	public StanzaBloccata(String nome) {
		this(nome, Direzione.SUD, "passpartou");
	}
	
	public StanzaBloccata(String nome, Direzione direzione, String Attrezzo) {
		super(nome);
		this.direzione = direzione;
		this.attrezzoSbloccaDirezione = Attrezzo;
	}
	
	@Override
	public Stanza getStanzaAdiacente (Direzione dir) {
		if(dir.equals(this.direzione)) {
			if(!this.hasAttrezzo(this.attrezzoSbloccaDirezione)) {
				return this;
			}
		}
		return super.getStanzaAdiacente(dir);
	}
	
	@Override
	public String toString() {
		// Non ricreiamo i cicli! Chiediamo a "super" (Stanza) di fare il grosso del lavoro
		String stringaOriginale = super.toString();
		// Poi aggiungiamo solo l'informazione della porta bloccata usando le variabili giuste
		return stringaOriginale + "\nAttenzione: in questa stanza la porta" + this.direzione +
				" è bloccata! Serve un " + this.attrezzoSbloccaDirezione + " per aprirla.";
	} 

}
