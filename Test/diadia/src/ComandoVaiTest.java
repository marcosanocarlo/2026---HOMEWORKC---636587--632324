package diadia.src;

import static org.junit.jupiter.api.Assertions.*;


import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.BeforeEach;

import it.uniroma3.diadia.Partita;
import it.uniroma3.diadia.ambienti.Direzione;
import it.uniroma3.diadia.ambienti.Labirinto;
import it.uniroma3.diadia.ambienti.Stanza;
import it.uniroma3.diadia.comandi.ComandoVai;
import it.uniroma3.diadia.IO;
import it.uniroma3.diadia.IOSimulator;


class ComandoVaiTest {
	private Partita partita;
	private Stanza stanzaIniziale;
	private Stanza stanzaFinale;
	private ComandoVai comandoVai;
	private Labirinto labirinto;

	@Test
	void TestDirezioneNull_LabirintoMonolocale_RimaneAllInizio() {
		// 1. Costruiamo un labirinto "Monolocale"
		Labirinto monolocale = Labirinto.newBuilder()
				.addStanzaIniziale("Inizio")
				.getLabirinto();
		
		Partita partita = new Partita(monolocale);
		ComandoVai comandoVai = new ComandoVai();
		
		// IMPORTANTISSIMO: Diamo un finto IO al comando, altrimenti andrà in NullPointerException
				// quando proverà a stampare "Dove vuoi andare?"
		IO ioFinto = new IOSimulator(new String[]{});
		comandoVai.setIO(ioFinto);
		
		// 2. Eseguiamo il comando senza direzione
		comandoVai.setParametro(null);
		comandoVai.esegui(partita);
		
		// 3. Verifichiamo che la stanza corrente si chiami ancora "Inizio"
		assertEquals("Inizio", partita.getStanzaCorrente().getNome());
	}
	
	@Test
	void TestDirezioneDirezioneCorretta_LabirintoBilocale_CambiaStanza_DiminuisceCFU() {
		// 1. Costruiamo un labirinto "Bilocale"
		Labirinto bilocale = Labirinto.newBuilder()
				.addStanzaIniziale("Inizio")
				.addStanza("Fine")
				.addAdiacenza("Inizio", "Fine", Direzione.EST)
				.getLabirinto();
		
		Partita partita = new Partita(bilocale);
		ComandoVai comandoVai = new ComandoVai();
		comandoVai.setIO(new IOSimulator(new String[]{}));
		
		// 2. Eseguiamo il comando verso est
		comandoVai.setParametro("Est");
		comandoVai.esegui(partita);
		
		// 3. Verifichiamo il cambio di stanza e la perdita di 1 CFU
		assertEquals("Fine", partita.getStanzaCorrente().getNome());
		assertEquals(19, partita.getGiocatore().getCfu());
	}
	
	@Test
	void testDirezioneInesistente_LabirintoBilocale_RimaneAllInizio() {
		// 1. Costruiamo lo stesso labirinto "Bilocale"
		Labirinto bilocale = Labirinto.newBuilder()
				.addStanzaIniziale("Inizio")
				.addStanza("Fine")
				.addAdiacenza("Inizio", "Fine", Direzione.EST)
				.getLabirinto();
		
		Partita partita = new Partita(bilocale);
		ComandoVai comandoVai = new ComandoVai();
		comandoVai.setIO(new IOSimulator(new String[]{}));
		
		// 2. Proviamo ad andare a nord (dove non c'è una porta)
		comandoVai.setParametro("nord");
		comandoVai.esegui(partita);
		
		// 3. Verifichiamo che il giocatore abbia sbattuto contro il muro e sia rimasto lì
		assertEquals("Inizio", partita.getStanzaCorrente().getNome());
	}
	
}
