package diadia.src;

import static org.junit.jupiter.api.Assertions.*;

import java.util.Scanner;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.BeforeEach;

import it.uniroma3.diadia.IOConsole;
import it.uniroma3.diadia.Partita;
import it.uniroma3.diadia.ambienti.Labirinto;
import it.uniroma3.diadia.ambienti.Stanza;
import it.uniroma3.diadia.attrezzi.Attrezzo;
import it.uniroma3.diadia.comandi.Comando;
import it.uniroma3.diadia.comandi.ComandoPosa;


class ComandoPosaTest {
	private Partita partita;
	private Stanza stanzaIniziale;
	private Attrezzo osso;
	private Comando comandoPosa;
	private IOConsole console;
	private Scanner scanner;
	
	@BeforeEach
	public void setUp() {
		// 1. Usiamo il nostro potente Builder per creare un monolocale istantaneo
		Labirinto labirinto = Labirinto.newBuilder()
				.addStanzaIniziale("Atrio")
				.getLabirinto();
				
		this.partita = new Partita(labirinto);
		this.comandoPosa = new ComandoPosa();
		this.console = new IOConsole(scanner);
		this.comandoPosa.setIO(console);
		
		this.stanzaIniziale = new Stanza("stanza");
		this.osso = new Attrezzo("Osso" ,4);
		this.partita.setStanzaCorrente(stanzaIniziale);
		
		
		
		this.partita.getGiocatore().getBorsa().addAttrezzo(osso);
	}
	
	@Test
	void testSenzaOggetto() {
		
		this.comandoPosa.setParametro(null);
		this.comandoPosa.esegui(this.partita);
		
		// L'osso deve trovarsi ancora nella borsa
		assertTrue(this.partita.getGiocatore().getBorsa().hasAttrezzo("Osso"));
		
		// La stanza deve essere ancora vuota
		assertFalse(this.partita.getStanzaCorrente().hasAttrezzo("Osso"));
	}
	
	@Test
	void testOggettoPosato() {
		
		this.comandoPosa.setParametro(osso.getNome());
		this.comandoPosa.esegui(this.partita);
		
		assertTrue(this.partita.getStanzaCorrente().hasAttrezzo("Osso"));
		
		assertFalse(this.partita.getGiocatore().getBorsa().hasAttrezzo("Osso"));
	}
	
	@Test
	void testOggettoInesistente() {
		this.comandoPosa.setParametro("Torcia");
		this.comandoPosa.esegui(this.partita);
		
		assertFalse(this.partita.getStanzaCorrente().hasAttrezzo("Torcia"));
		
		assertFalse(this.partita.getGiocatore().getBorsa().hasAttrezzo("Torcia"));	
		
	}

}
