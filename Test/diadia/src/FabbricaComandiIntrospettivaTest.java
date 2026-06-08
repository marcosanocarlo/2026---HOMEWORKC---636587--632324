package diadia.src;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import it.uniroma3.diadia.comandi.Comando;
import it.uniroma3.diadia.comandi.ComandoFine;
import it.uniroma3.diadia.comandi.ComandoNonValido;
import it.uniroma3.diadia.comandi.ComandoVai;
import it.uniroma3.diadia.comandi.FabbricaComandiIntrospettiva;

public class FabbricaComandiIntrospettivaTest {
	private FabbricaComandiIntrospettiva fabbrica;
	
	@BeforeEach
	public void setUp() {
		this.fabbrica = new FabbricaComandiIntrospettiva();
	}
	
	@Test
	public void testCostruisciComando_ComandoEsistente_SenzaParametro() {
		Comando comando = this.fabbrica.costruisciComando("fine");
		
		// Verifichiamo che l'introspezione abbia creato ESATTAMENTE la classe ComandoFine
		assertEquals(ComandoFine.class, comando.getClass());
	}
	
	@Test
	public void testCostruisciComando_ComandoEsistente_ConParametro() {
		Comando comando = this.fabbrica.costruisciComando("vai nord");
		
		// Verifichiamo la classe e che il parametro sia stato "agganciato" correttamente
		assertEquals(ComandoVai.class, comando.getClass());
		assertEquals("nord", comando.getParametro());
	}
	
	@Test
	public void testCostruisciComando_ComandoInesistente_CatturaEccezione() {
		Comando comando = this.fabbrica.costruisciComando("vola");
		
		// Qui testiamo la tenuta del try-catch! 
		// "ComandoVola" non esiste, quindi Java lancia ClassNotFoundException.
		// La fabbrica lo deve catturare e trasformare in un ComandoNonValido.
		assertEquals(ComandoNonValido.class, comando.getClass());
	}

	@Test
	public void testCostruisciComando_StringaVuota() {
		Comando comando = this.fabbrica.costruisciComando("");
		
		// L'utente ha premuto solo invio
		assertEquals(ComandoNonValido.class, comando.getClass());
	}
}
