package it.uniroma3.diadia.comandi;

import it.uniroma3.diadia.IO;
import it.uniroma3.diadia.IOConsole;
import it.uniroma3.diadia.Partita;

public class ComandoGuarda extends AbstractComando{
	
	@Override
	public void esegui(Partita partita) {
		// TODO Auto-generated method stub
		getIO().mostraMessaggio("Si stampano tutte le informazioni della Stanza corrente:\n");
		getIO().mostraMessaggio(partita.getStanzaCorrente().getDescrizione());
		
		getIO().mostraMessaggio("Si stampano le informazioni sullo stato della partita: \n");
		getIO().mostraMessaggio("I cfu sono: " + partita.getGiocatore().getCfu());
		getIO().mostraMessaggio("Gli oggetti nella borsa sono: " + partita.getGiocatore().getBorsa().toString());
	}
}
