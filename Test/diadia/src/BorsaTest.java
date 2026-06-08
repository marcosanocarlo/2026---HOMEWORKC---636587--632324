package diadia.src;

import static org.junit.Assert.*;
import org.junit.Before;
import org.junit.Test;
import it.uniroma3.diadia.attrezzi.Attrezzo;
import it.uniroma3.diadia.giocatore.Borsa;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.SortedSet;

public class BorsaTest {
	private Borsa borsa;
	private Attrezzo piuma;
    private Attrezzo libro;
    private Attrezzo ps;
    private Attrezzo piombo;
	
	@Before
	public void setUp() {
		// Prepariamo una borsa vuota prima di ogni test
		this.borsa = new Borsa(20);
		
		// Creiamo gli attrezzi "minimali" scelti dal professore
        this.piuma = new Attrezzo("piuma", 1);
        this.libro = new Attrezzo("libro", 5);
        this.ps = new Attrezzo("ps", 5);
        this.piombo = new Attrezzo("piombo", 10);
        
        // Li inseriamo in ordine casuale
        this.borsa.addAttrezzo(piombo);
        this.borsa.addAttrezzo(ps);
        this.borsa.addAttrezzo(piuma);
        this.borsa.addAttrezzo(libro);
	}
	
	@Test
	public void testGetSortedSetOrdinatoPerPeso_StessoPesoNomiDiversiRimangonoDistinti() {
		// 1. Creiamo due attrezzi con lo STESSO peso ma nomi diversi
		Attrezzo piuma = new Attrezzo("piuma", 1);
		Attrezzo spillo = new Attrezzo("spillo", 1);
		
		// 2. Li aggiungiamo alla borsa
		this.borsa.addAttrezzo(piuma);
		this.borsa.addAttrezzo(spillo);
		
		// 3. Estraiamo il SortedSet
		SortedSet<Attrezzo> setOrdinato = this.borsa.getSortedSetOrdinatoPerPeso();
		
		// 4. VERIFICA FONDAMENTALE: Il Set deve contenere 2 elementi, non 1!
        // Se il comparatore guardasse solo il peso, la dimensione sarebbe 1.
		assertEquals("Il set dovrebbe contenere 2 attrezzi distinti", 2, setOrdinato.size());
		
		// 5. Verifica Opzionale (ma bella): Controlliamo che l'ordine alfabetico sia rispettato
		Iterator<Attrezzo> it = setOrdinato.iterator();
		// "piuma" viene prima di "spillo" in ordine alfabetico
		assertEquals("piuma", it.next().getNome());
		assertEquals("spillo", it.next().getNome());
	}
	
	@Test
	public void testGetContenutoOrdinatoPerPeso() {
		List<Attrezzo> lista = this.borsa.getContenutoOrdinatoPerPeso();
		
		// Verifichiamo che l'ordine sia: piuma (1), libro (5), ps (5), piombo (10)
        // Nota: 'libro' viene prima di 'ps' per ordine alfabetico a parità di peso
		Iterator<Attrezzo> it = lista.iterator();
		assertEquals("piuma", it.next().getNome());
		assertEquals("libro", it.next().getNome());
		assertEquals("ps", it.next().getNome());
		assertEquals("piombo", it.next().getNome());
	}
	
	@Test
	public void testGetContenutoOrdinatoPerNome() {
		SortedSet<Attrezzo> set = this.borsa.getContenutoOrdinatoPerNome();
		
		// Ordine alfabetico puro: libro, piombo, piuma, ps
        Iterator<Attrezzo> it = set.iterator();
        assertEquals("libro", it.next().getNome());
        assertEquals("piombo", it.next().getNome());
        assertEquals("piuma", it.next().getNome());
        assertEquals("ps", it.next().getNome());
	}
	
	@Test
	public void testGetContenutoRaggruppatoPerPeso() {
		Map<Integer, Set<Attrezzo>> mappa = this.borsa.getContenutoRaggruppatoPerPeso();
		
		// Verifichiamo che ci siano 3 "gruppi" di peso (1, 5, 10)
		assertEquals(3, mappa.keySet().size());
		
		// Verifichiamo il contenuto della scatola da 5kg (deve contenere 'libro' e 'ps')
		Set<Attrezzo> attrezziPeso5 = mappa.get(5);
		assertEquals(2, attrezziPeso5.size());
		assertTrue(attrezziPeso5.contains(this.libro));
		assertTrue(attrezziPeso5.contains(this.ps));
	}
	
	@Test
	public void testGetSortedSetOrdinatoPerPeso_ElementiStessoPesoNonCancellati() {
		SortedSet<Attrezzo> set = this.borsa.getSortedSetOrdinatoPerPeso();
		
		// Il set non deve eliminare 'libro' o 'ps' solo perché hanno lo stesso peso!
        // Deve contenere tutti e 4 gli elementi iniziali.
		assertEquals(4, set.size());
	}
}
