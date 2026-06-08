package diadia.src;

import static org.junit.jupiter.api.Assertions.*;



import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.BeforeEach;
import it.uniroma3.diadia.DiaDia;
import it.uniroma3.diadia.IOSimulator;
import it.uniroma3.diadia.ambienti.Direzione;
import it.uniroma3.diadia.ambienti.Labirinto;

class DiaDiaTest {
	
	private Labirinto labirintoDiTest;
	
	@BeforeEach
    public void setUp() {
        // Creiamo un labirinto in miniatura "su misura" per questi test!
        // Ha un Atrio (con un osso), una stanza a Sud (N10) e una a Nord (Biblioteca/Vittoria)
        this.labirintoDiTest = Labirinto.newBuilder()
                .addStanzaIniziale("Atrio").addAttrezzo("osso", 1)
                .addStanzaVincente("Biblioteca")
                .addStanza("Aula N10")
                .addAdiacenza("Atrio", "Aula N10", Direzione.SUD)
                .addAdiacenza("Aula N10", "Atrio", Direzione.NORD)
                .addAdiacenza("Atrio", "Biblioteca", Direzione.NORD)
                .getLabirinto();
    }

	@Test
	public void testPartitaTerminataSubito() {
		String[] comandiFiniti = {"fine"};
		
		IOSimulator io = new IOSimulator(comandiFiniti);
		
		DiaDia gioco = new DiaDia(this.labirintoDiTest, io);
		
		gioco.gioca();
		
		assertTrue(io.hasMessaggio("Grazie per aver giocato"));	
	}
	
	@Test
	public void testPartitaVinta() {
		String[] comandiFiniti = {"vai sud", "vai nord", "vai nord"};
		
		IOSimulator io = new IOSimulator(comandiFiniti);
		
		DiaDia gioco = new DiaDia(this.labirintoDiTest, io);
		
		gioco.gioca();
		
		assertTrue(io.hasMessaggio("Hai vinto!"));
	}
	
	@Test
	public void testRaccoltaOggetti() {
		String[] comandiFiniti = {"prendi osso", "vai nord", "vai nord"};
		
		IOSimulator io = new IOSimulator(comandiFiniti);
		
		DiaDia gioco = new DiaDia(this.labirintoDiTest, io);
		
		gioco.gioca();
		
		// N.B. Assicurati che ComandoPrendi stampi esattamente questa frase!
        // Se il comando stampa una frase diversa, il test fallirà finché non allinei le stringhe.
		assertTrue(io.hasMessaggio("L'oggetto: osso è stato aggiunto alla borsa."));
	}

}
