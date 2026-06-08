package it.uniroma3.diadia.comandi;

import it.uniroma3.diadia.Partita;
import it.uniroma3.diadia.attrezzi.Attrezzo;
import it.uniroma3.diadia.personaggi.AbstractPersonaggio;

public class ComandoRegala extends AbstractComando{
	
	@Override
	public void esegui(Partita partita) {
		// 1. Controlliamo se c'è un personaggio nella stanza
		AbstractPersonaggio personaggio = partita.getStanzaCorrente().getPersonaggio();
		if(personaggio != null) {
			this.getIO().mostraMessaggio("Non c'è nessun personaggio a cui regalare qualcosa in questa stanza.");
            return;
		}
		
		// 2. Controlliamo se l'utente ha scritto il parametro (cosa regalare)
        if (this.getParametro() == null) {
            this.getIO().mostraMessaggio("Cosa vuoi regalare? Specifica un attrezzo.");
            return;
        }

        // 3. Controlliamo se l'attrezzo è effettivamente nella borsa
        Attrezzo attrezzoDaRegalare = partita.getGiocatore().getBorsa().getAttrezzo(this.getParametro());
        if (attrezzoDaRegalare == null) {
            this.getIO().mostraMessaggio("Non hai nessun attrezzo chiamato '" + this.getParametro() + "' nella tua borsa!");
            return;
        }

        // 4. Rimuoviamo l'attrezzo dalla borsa definitivamente
        partita.getGiocatore().getBorsa().removeAttrezzo(this.getParametro());
        
        // 5. Consegniamo il regalo al personaggio e stampiamo la sua reazione!
        String rispostaPersonaggio = personaggio.riceviRegalo(attrezzoDaRegalare, partita);
        this.getIO().mostraMessaggio(rispostaPersonaggio);
	}
}