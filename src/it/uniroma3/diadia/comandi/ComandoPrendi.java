  package it.uniroma3.diadia.comandi;

import it.uniroma3.diadia.IO;
import it.uniroma3.diadia.IOConsole;
import it.uniroma3.diadia.Partita;
import it.uniroma3.diadia.ambienti.Stanza;
import it.uniroma3.diadia.attrezzi.Attrezzo;

public class ComandoPrendi extends AbstractComando{
	
	@Override
	public void esegui(Partita partita) {
		// TODO Auto-generated method stub
		Stanza stanza= partita.getStanzaCorrente();
		
		if(this.getParametro() == null) {
			getIO().mostraMessaggio("Devi specificare il nome dell'oggetto che vuoi raccogliere\n");
			return;
		}
		
		Attrezzo attrezzo = stanza.getAttrezzo(getParametro());
		
		if(attrezzo != null) {
			
			if(partita.getGiocatore().getBorsa().addAttrezzo(attrezzo)) {
				stanza.removeAttrezzo(attrezzo);
				this.getIO().mostraMessaggio("L'oggetto: " + getParametro() + " è stato aggiunto alla borsa.");
			}else {
				this.getIO().mostraMessaggio("L'oggetto: " + getParametro() + " è troppo pesante o la borsa è piena.");
				return;
			}
		}else {
			this.getIO().mostraMessaggio("L'oggetto: " + getParametro() + " non è presente nella stanza.");
		}
	}
}
