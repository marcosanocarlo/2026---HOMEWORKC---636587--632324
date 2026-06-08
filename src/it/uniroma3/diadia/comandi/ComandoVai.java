package it.uniroma3.diadia.comandi;

import it.uniroma3.diadia.IO;
import it.uniroma3.diadia.Partita;
import it.uniroma3.diadia.ambienti.Direzione;
import it.uniroma3.diadia.ambienti.Stanza;

public class ComandoVai extends AbstractComando{
 
    @Override
    public void esegui(Partita partita) {
        Stanza stanzaCorrente = partita.getStanzaCorrente();
        Stanza prossimaStanza = null;
        
        if (this.getParametro()==null) {
            System.out.println("Dove vuoi andare? \nDevi specificare una direzione");
            return;
        }
        
        Direzione direzioneScelta;
        try {
            // valueOf() si aspetta la stringa esattamente maiuscola (es. "NORD").
            direzioneScelta = Direzione.valueOf(this.getParametro().toUpperCase());
        } catch (IllegalArgumentException e) {
            // Se l'utente digita "vai pippo", valueOf() va in errore e noi lo catturiamo!
            this.getIO().mostraMessaggio("Direzione inesistente: " + this.getParametro());
            return;
        }
        
        prossimaStanza = stanzaCorrente.getStanzaAdiacente(direzioneScelta);
        if (prossimaStanza==null) {
            this.getIO().mostraMessaggio("Direzione inesistente");
            return;
        }
        
        partita.setStanzaCorrente(prossimaStanza);
        System.out.println(partita.getStanzaCorrente().getNome());
        partita.getGiocatore().setCfu(partita.getGiocatore().getCfu()-1);
    }
}