package it.uniroma3.diadia.personaggi;

import it.uniroma3.diadia.Partita;
import it.uniroma3.diadia.attrezzi.Attrezzo;

public class Cane extends AbstractPersonaggio {

	private static final String MESSAGGIO_MORSO = "Grrr... WOFF! Il cane ti ha morso. Hai perso 1 CFU.";
	
	private static final String CIBO_PREFERITO = "osso";
	private Attrezzo attrezzoDaLasciare;

	public Cane(String nome, String presentazione, Attrezzo attrezzoDaLasciare) {
		super(nome, presentazione);
		this.attrezzoDaLasciare = attrezzoDaLasciare;
	}

	@Override
	public String agisci(Partita partita) {
		int cfuAttuali = partita.getGiocatore().getCfu();
		partita.getGiocatore().setCfu(cfuAttuali - 1);
		return MESSAGGIO_MORSO;
	}

	@Override
	public String riceviRegalo(Attrezzo attrezzo, Partita partita) {
		// Controllo: è il suo cibo preferito?
		if(attrezzo.getNome().equals(CIBO_PREFERITO)) {
			if(this.attrezzoDaLasciare != null) {
				// Lascia cadere il regalo
				partita.getStanzaCorrente().addAttrezzo(this.attrezzoDaLasciare);
				this.attrezzoDaLasciare = null;
			}
			return "Arf arf! Gnam... Ha gradito l'osso e ti ha lasciato un oggetto a terra.";
		}else {
			// Se non è l'osso, morde!
			partita.getGiocatore().setCfu(partita.getGiocatore().getCfu() - 1);
			return "Grrr! Non mi piace questo oggetto! Ti mordo e ti tolgo 1 CFU!";
		}
	}
}