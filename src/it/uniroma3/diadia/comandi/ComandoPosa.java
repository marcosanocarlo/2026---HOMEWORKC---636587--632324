package it.uniroma3.diadia.comandi;

import it.uniroma3.diadia.IO;
import it.uniroma3.diadia.IOConsole;
import it.uniroma3.diadia.Partita;
import it.uniroma3.diadia.attrezzi.Attrezzo;
import it.uniroma3.diadia.giocatore.Borsa;

public class ComandoPosa extends AbstractComando{
	
	@Override
	public void esegui(Partita partita) {
		// TODO Auto-generated method stub
		Borsa borsa = partita.getGiocatore().getBorsa();
		
		if (this.getParametro() == null) {
			this.getIO().mostraMessaggio("Se vuoi posare qualcosa devi specificare");
			return ;
		}
		
		if(borsa.isEmpty()) {
			this.getIO().mostraMessaggio("La borsa è vuota");
			return;
		}
		
		if(borsa.hasAttrezzo(this.getParametro())) {
			Attrezzo attrezzo = borsa.getAttrezzo(this.getParametro());
			
			
			partita.getStanzaCorrente().addAttrezzo(attrezzo);
			partita.getGiocatore().getBorsa().removeAttrezzo(attrezzo.getNome());
			
			this.getIO().mostraMessaggio("L'oggetto: " + attrezzo + " è stato posato.\n");
		}else {
			this.getIO().mostraMessaggio("L'oggetto: " + this.getParametro() + " non è presente nella borsa.\n");
		}
	}
}
