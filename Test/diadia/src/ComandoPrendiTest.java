package diadia.src;

import static org.junit.jupiter.api.Assertions.*;

import java.util.Scanner;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import it.uniroma3.diadia.IOConsole;
import it.uniroma3.diadia.Partita;
import it.uniroma3.diadia.ambienti.Labirinto;
import it.uniroma3.diadia.ambienti.Stanza;
import it.uniroma3.diadia.attrezzi.Attrezzo;
import it.uniroma3.diadia.comandi.ComandoPrendi;

class ComandoPrendiTest {
	private Partita partita;
	private IOConsole console;
	private ComandoPrendi comando;
	private Attrezzo attrezzo;
	private Attrezzo pesante;
	private Stanza stanza;
	private Labirinto labirinto;
	private Scanner scanner;
	
	@BeforeEach
	public void setUp() {
		this.partita = new Partita(labirinto);
		this.comando = new ComandoPrendi();
		this.console = new IOConsole(scanner);
		this.comando.setIO(console);
		this.attrezzo = new Attrezzo("Osso", 4);
		this.pesante = new Attrezzo ("Anguria", 145);
		this.stanza = new Stanza("Stanza");
		
		this.partita.setStanzaCorrente(stanza);
		this.stanza.addAttrezzo(pesante);
		this.stanza.addAttrezzo(attrezzo);	
	}
	
	
	
	@Test
	void testSenzaOggetto() {
		this.comando.setParametro(null);
		this.comando.esegui(this.partita);
		
		assertTrue(this.partita.getStanzaCorrente().hasAttrezzo(attrezzo.getNome()));
	}
	
	@Test
	void testPrendoOggetto() {
		this.comando.setParametro(this.attrezzo.getNome());
		this.comando.esegui(this.partita);
		
		assertTrue(this.partita.getGiocatore().getBorsa().hasAttrezzo(this.attrezzo.getNome()));
		
		assertFalse(this.partita.getStanzaCorrente().hasAttrezzo(this.attrezzo.getNome()));
	}
	
	@Test
	void testOggettoinesistente() {
		this.comando.setParametro("Torcia");
		this.comando.esegui(this.partita);
		
		assertFalse(this.partita.getGiocatore().getBorsa().hasAttrezzo("Torcia"));
		
		assertFalse(this.partita.getStanzaCorrente().hasAttrezzo("Torcia"));
	}
	
	@Test
	void testOggettoTroppoPesante() {
		this.comando.setParametro(pesante.getNome());
		this.comando.esegui(this.partita);
		
		assertFalse(this.partita.getGiocatore().getBorsa().hasAttrezzo(this.pesante.getNome()));
		
		assertTrue(this.partita.getStanzaCorrente().hasAttrezzo(this.pesante.getNome()));
	}

}
