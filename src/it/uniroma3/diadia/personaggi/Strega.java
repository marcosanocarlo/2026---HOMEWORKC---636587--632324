package it.uniroma3.diadia.personaggi;

import it.uniroma3.diadia.Partita;
import it.uniroma3.diadia.ambienti.Direzione;
import it.uniroma3.diadia.ambienti.Stanza;
import it.uniroma3.diadia.attrezzi.Attrezzo;

public class Strega extends AbstractPersonaggio {

	private static final String MESSAGGIO_SALUTATA = "Sei stato molto educato a salutarmi! Ti mando nella stanza con più attrezzi.";
	private static final String MESSAGGIO_NON_SALUTATA = "Che maleducato! Non mi hai salutata! Ti sbatto nella stanza con meno attrezzi.";

	public Strega(String nome, String presentazione) {
		super(nome, presentazione);
	}

	@Override
	public String agisci(Partita partita) {
		String msg;
		boolean salutata = this.haSalutato();

		Stanza stanzaCorrente = partita.getStanzaCorrente();
		Stanza stanzaDestinazione = null;
		
		int maxAttrezzi = -1;
		int minAttrezzi = 10000; // Un numero alto di partenza per trovare il minimo

		// Esaminiamo tutte le stanze adiacenti per trovare quella adatta
		for (Direzione direzione : stanzaCorrente.getDirezioni()) {
			Stanza adiacente = stanzaCorrente.getStanzaAdiacente(direzione);
			if (adiacente != null) {
				int numeroAttrezzi = adiacente.getAttrezzi().size();
				
				// Se è stata salutata, cerchiamo il MASSIMO degli attrezzi
				if (salutata && numeroAttrezzi > maxAttrezzi) {
					maxAttrezzi = numeroAttrezzi;
					stanzaDestinazione = adiacente;
				}
				
				// Se NON è stata salutata, cerchiamo il MINIMO degli attrezzi
				if (!salutata && numeroAttrezzi < minAttrezzi) {
					minAttrezzi = numeroAttrezzi;
					stanzaDestinazione = adiacente;
				}
			}
		}

		// Se abbiamo trovato una stanza in cui spostarlo, lo facciamo
		if (stanzaDestinazione != null) {
			partita.setStanzaCorrente(stanzaDestinazione);
			msg = salutata ? MESSAGGIO_SALUTATA : MESSAGGIO_NON_SALUTATA;
		} else {
			msg = "Non ci sono stanze adiacenti in cui posso spostarti!";
		}

		return msg;
	}

	@Override
	public String riceviRegalo(Attrezzo attrezzo, Partita partita) {
		
		return "AHAHAH! Che bel regalo! Ora è mio e non te lo restituisco più!";
	}
}