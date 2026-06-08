package it.uniroma3.diadia.comandi;

import it.uniroma3.diadia.IO;
import it.uniroma3.diadia.IOConsole;
import it.uniroma3.diadia.Partita;
import it.uniroma3.diadia.attrezzi.Attrezzo;

public class ComandoAiuto extends AbstractComando{

	@Override
	public void esegui(Partita partita) {
		// Usiamo il getter dell'IO fornito dalla superclasse AbstractComando!
		for(String comando: AbstractComando.getComandiDisponibili()) {
			this.getIO().mostraMessaggio(comando + " ");
		}
		this.getIO().mostraMessaggio("");
	}
}
