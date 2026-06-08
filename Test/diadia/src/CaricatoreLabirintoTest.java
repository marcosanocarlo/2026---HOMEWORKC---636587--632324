package diadia.src;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.Test;

import it.uniroma3.diadia.ambienti.CaricatoreLabirinto;
import it.uniroma3.diadia.ambienti.Direzione;
import it.uniroma3.diadia.ambienti.Labirinto;

import java.io.StringReader;

class CaricatoreLabirintoTest {

    @Test
    void testCaricatore_LabirintoMonolocale() throws Exception {
        // Fixture: un labirinto con una sola stanza
        String script = "Stanze:\n" +
                        "Atrio\n" +
                        "Estremi:\n" +
                        "Atrio\n" +
                        "Atrio\n" +
                        "Attrezzi:\n" +
                        "Uscite:\n";

        StringReader stringReader = new StringReader(script);
        CaricatoreLabirinto caricatore = new CaricatoreLabirinto(stringReader);
        
        caricatore.carica();
        Labirinto labirinto = caricatore.getLabirinto();

        assertEquals("Atrio", labirinto.getEntrata().getNome());
        assertEquals("Atrio", labirinto.getUscita().getNome());
    }

    @Test
    void testCaricatore_LabirintoBilocaleConAttrezzo() throws Exception {
        // Fixture: esatta sintassi proposta nella slide del professore
        String script = "Stanze:\n" +
                        "N10\n" +
                        "Biblioteca\n" +
                        "Estremi:\n" +
                        "N10\n" +
                        "Biblioteca\n" +
                        "Attrezzi:\n" +
                        "Osso 5 N10\n" +
                        "Uscite:\n" +
                        "N10 nord Biblioteca\n" +
                        "Biblioteca sud N10\n";

        StringReader stringReader = new StringReader(script);
        CaricatoreLabirinto caricatore = new CaricatoreLabirinto(stringReader);
        
        caricatore.carica();
        Labirinto labirinto = caricatore.getLabirinto();

        // 1. Verifichiamo gli estremi
        assertEquals("N10", labirinto.getEntrata().getNome());
        assertEquals("Biblioteca", labirinto.getUscita().getNome());

        // 2. Verifichiamo che i collegamenti (Uscite) siano giusti
        assertEquals("Biblioteca", labirinto.getEntrata().getStanzaAdiacente(Direzione.NORD).getNome());
        
        // 3. Verifichiamo che l'attrezzo sia finito nella stanza corretta
        assertTrue(labirinto.getEntrata().hasAttrezzo("Osso"));
    }
}