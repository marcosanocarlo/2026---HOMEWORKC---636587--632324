package it.uniroma3.diadia.comandi;

import it.uniroma3.diadia.IO;
import it.uniroma3.diadia.Partita;

public class ComandoFine extends AbstractComando{
	
	@Override
	public void esegui(Partita partita) {
		this.getIO().mostraMessaggio("Grazie per aver giocato");
		partita.setFinita();
	}
}
