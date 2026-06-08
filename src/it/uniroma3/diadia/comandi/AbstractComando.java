package it.uniroma3.diadia.comandi;

import it.uniroma3.diadia.IO;
import it.uniroma3.diadia.Partita;
import java.io.File;
import java.net.URL;
import java.util.ArrayList;
import java.util.List;

/**
 * Classe astratta che fornisce un'implementazione di default per i metodi
 * dell'interfaccia Comando, riducendo il codice duplicato nelle sottoclassi.
 */
public abstract class AbstractComando implements Comando{
	
	// Elenco STATICO: sarà condiviso da tutti i comandi e calcolato una volta sola
	private static List<String> comandiDisponibili;
	
	/**
     * Costruttore: esegue la scansione della cartella (package) la prima
     * volta che viene istanziato un comando concreto.
     */
	public AbstractComando() {
        // Se la lista è vuota, significa che è il primissimo comando creato nel gioco
        if (comandiDisponibili == null) {
            comandiDisponibili = new ArrayList<>();
            try {
                // 1. Troviamo fisicamente la cartella dove si trova questo file
                URL url = this.getClass().getResource(".");
                if (url != null) {
                    File cartella = new File(url.getFile());
                    File[] fileClassi = cartella.listFiles();
                    
                    if (fileClassi != null) {
                        for (File file : fileClassi) {
                            String nomeFile = file.getName();
                            
                            // 2. Regola della slide: Filtriamo solo le classi che iniziano con "Comando"
                            if (nomeFile.startsWith("Comando") && nomeFile.endsWith(".class")) {
                                
                                // 3. Estraiamo il nome. Es: "ComandoVai.class" diventa "vai"
                                // Tagliamo i primi 7 caratteri ("Comando") e gli ultimi 6 (".class")
                                String nomeComando = nomeFile.substring(7, nomeFile.length() - 6).toLowerCase();
                                comandiDisponibili.add(nomeComando);
                            }
                        }
                    }
                }
            } catch (Exception e) {
                // In caso di errore di lettura, la lista rimarrà vuota
            }
        }
    }

    /**
     * Metodo statico per permettere a ComandoAiuto di leggere l'elenco generato.
     */
    public static List<String> getComandiDisponibili() {
        return comandiDisponibili;
    }
	
	// Spostiamo qui i campi comuni a TUTTI i comandi
	private IO io;
	private String parametro;
	
	/**
	 * Il metodo esegui rimane astratto! Ogni comando specifico DOVRA' 
	 * implementarlo da solo per definire il suo comportamento unico.
	 */
	@Override
	public abstract void esegui(Partita partita);
	
	// --- IMPLEMENTAZIONI DI DEFAULT ---
	
	@Override
	public void setIO(IO io) {
		this.io = io;
	}
	
	public IO getIO() {
		return this.io;
	}
	
	@Override
	public String getParametro() {
		return this.parametro;
	}
	
	@Override
	public void setParametro(String parametro) {
		this.parametro = parametro;
	}
	
	/**
	 * Un trucco elegante per ottenere il nome del comando usando la Reflection,
	 * senza doverlo scrivere a mano in ogni sottoclasse!
	 * Es. Da "ComandoVai" estrae "Vai" e lo fa minuscolo: "vai".
	 */
	@Override
	public String getNome() {
		String nomeClasse = this.getClass().getSimpleName();
		if (nomeClasse.startsWith("Comando")) {
			return nomeClasse.substring(7).toLowerCase(); // Taglia i primi 7 caratteri ("Comando")
		}
		return nomeClasse.toLowerCase();
	}
}
