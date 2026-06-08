package diadia.src;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import it.uniroma3.diadia.ambienti.Labirinto;



class LabirintoTest {
	
	private Labirinto labirintoDiTest;
	
	@BeforeEach
	public void setUp() {
		// Prima di ogni test, usiamo il Builder per "scolpire" il nostro labirinto!
		this.labirintoDiTest = Labirinto.newBuilder()
				.addStanzaIniziale("Atrio")
				.addStanzaVincente("Biblioteca")
				.addAttrezzoAStanza("osso", 1, "Atrio")
				.getLabirinto(); // <-- FONDAMENTALE! Alla fine ci facciamo restituire il Labirinto costruito
	}
	

	@Test
	void testcreaLabirintoEntrata() {
		assertEquals("Atrio",this.labirintoDiTest.getEntrata().getNome(), "Il primo test ha fallito");
	}
	
	@Test
	void testcreaLabirintoUscita() {
		assertEquals("Biblioteca",this.labirintoDiTest.getUscita().getNome(), "Il secondo test ha fallito");
	}
	
	@Test
	void testcreaLabirintoAttrezzi() {
		assertTrue(this.labirintoDiTest.getEntrata().hasAttrezzo("osso"), "Il terzo test ha fallito");
	}

}
