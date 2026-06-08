package it.uniroma3.diadia;

import java.io.IOException;
import java.io.InputStream;
import java.util.Properties;

/**
 * Classe che gestisce il caricamento delle configurazioni dal file .properties.
 */
public class Configuratore {

    // NOME LOGICO del file, come richiesto dalla slide
    private static final String NOME_FILE = "diadia.properties";
    
    // Valori di backup in caso il file venga cancellato o sia illeggibile
    private static final int CFU_INIZIALI_DEFAULT = 20;
    private static final int PESO_MAX_BORSA_DEFAULT = 10;
    
    private static Properties prop = null;

    /**
     * Metodo privato che carica le proprietà la prima volta che vengono richieste.
     */
    private static void carica() {
        prop = new Properties();
        
        // IL TRUCCO: getResourceAsStream cerca il file partendo dal "classpath" (la cartella del codice)
        // senza bisogno di usare percorsi fisici come C:/...
        try (InputStream input = Configuratore.class.getClassLoader().getResourceAsStream(NOME_FILE)) {
            if (input != null) {
                prop.load(input);
            } else {
                System.err.println("File " + NOME_FILE + " non trovato. Uso parametri di default.");
            }
        } catch (IOException ex) {
            System.err.println("Errore nel caricamento del file " + NOME_FILE + ". Uso parametri di default.");
        }
    }

    public static int getCFU() {
        if (prop == null) {
            carica();
        }
        // Legge dal file e converte la stringa in un intero
        return Integer.parseInt(prop.getProperty("cfu_iniziali", String.valueOf(CFU_INIZIALI_DEFAULT)));
    }

    public static int getPesoMax() {
        if (prop == null) {
            carica();
        }
        return Integer.parseInt(prop.getProperty("peso_max_borsa", String.valueOf(PESO_MAX_BORSA_DEFAULT)));
    }
}