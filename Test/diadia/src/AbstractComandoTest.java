package diadia.src;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import it.uniroma3.diadia.IO;
import it.uniroma3.diadia.IOSimulator;
import it.uniroma3.diadia.Partita;
import it.uniroma3.diadia.comandi.AbstractComando;

class AbstractComandoTest {

	private AbstractComando comandoFittizio;

	/**
	 * Creiamo una classe concreta "usa e getta" solo per i test,
	 * estendendo AbstractComando.
	 */
	private class ComandoFittizio extends AbstractComando {
		@Override
		public void esegui(Partita partita) {
			// Lasciamo vuoto, qui non ci interessa testare la logica di esecuzione,
			// ma solo i metodi getter/setter forniti dalla superclasse.
		}
	}

	@BeforeEach
	public void setUp() {
		// Istanziamo la nostra classe finta
		this.comandoFittizio = new ComandoFittizio();
	}

	@Test
	public void testSetEGetParametro() {
		// All'inizio il parametro deve essere nullo
		assertNull(this.comandoFittizio.getParametro());
		
		// Impostiamo un parametro e verifichiamo che venga memorizzato correttamente
		this.comandoFittizio.setParametro("nord");
		assertEquals("nord", this.comandoFittizio.getParametro());
	}

	@Test
	public void testSetEGetIO() {
		// Prepariamo un finto IO
		IO io = new IOSimulator(new String[]{});
		
		this.comandoFittizio.setIO(io);
		
		// Verifichiamo che l'IO salvato sia esattamente quello che abbiamo passato
		assertEquals(io, this.comandoFittizio.getIO());
	}

	@Test
	public void testGetNome_EstrazioneAutomaticaTramiteReflection() {
		// Ricordi il trucchetto con la reflection nel getNome()?
		// Se la classe si chiama "ComandoFittizio", il metodo deve restituire "fittizio".
		assertEquals("fittizio", this.comandoFittizio.getNome());
	}
}