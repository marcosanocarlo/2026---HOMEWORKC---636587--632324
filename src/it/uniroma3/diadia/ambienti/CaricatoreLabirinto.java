package it.uniroma3.diadia.ambienti;

import java.io.BufferedReader;
import java.io.Reader;
import java.util.Scanner;

public class CaricatoreLabirinto {

    private final String MARKER_STANZE = "Stanze:";
    private final String MARKER_STANZE_BUIE = "StanzeBuie:";
    private final String MARKER_STANZE_BLOCCATE = "StanzeBloccate:";
    private final String MARKER_STANZE_MAGICHE = "StanzeMagiche:";
    private final String MARKER_MAGHI = "Maghi:";
    private final String MARKER_CANI = "Cani:";
    private final String MARKER_STREGHE = "Streghe:";
    private final String MARKER_ESTREMI = "Estremi:";
    private final String MARKER_ATTREZZI = "Attrezzi:";
    private final String MARKER_USCITE = "Uscite:";

    private BufferedReader reader;
    private Labirinto.LabirintoBuilder builder;
    private String rigaCorrente;

    public CaricatoreLabirinto(Reader reader) {
        this.reader = new BufferedReader(reader);
        this.builder = Labirinto.newBuilder();
    }

    public void carica() throws Exception {
        this.rigaCorrente = this.reader.readLine();
        
        while (this.rigaCorrente != null) {
            this.rigaCorrente = this.rigaCorrente.trim();
            if (this.rigaCorrente.isEmpty()) {
                this.rigaCorrente = this.reader.readLine();
                continue;
            }

            switch (this.rigaCorrente) {
                case MARKER_STANZE: leggiECreaStanze(); break;
                case MARKER_STANZE_BUIE: leggiECreaStanzeBuie(); break;
                case MARKER_STANZE_BLOCCATE: leggiECreaStanzeBloccate(); break;
                case MARKER_STANZE_MAGICHE: leggiECreaStanzeMagiche(); break;
                case MARKER_MAGHI: leggiECreaMaghi(); break;
                case MARKER_CANI: leggiECreaCani(); break;
                case MARKER_STREGHE: leggiECreaStreghe(); break;
                case MARKER_ESTREMI: leggiECreaEstremi(); break;
                case MARKER_ATTREZZI: leggiECreaAttrezzi(); break;
                case MARKER_USCITE: leggiECreaUscite(); break;
                default:
                    // Se non riconosciamo il comando, passiamo alla riga successiva
                    this.rigaCorrente = this.reader.readLine();
                    break;
            }
        }
    }

    public Labirinto getLabirinto() {
        return this.builder.getLabirinto();
    }

    // --- METODI DI LETTURA STANZE ---

    private void leggiECreaStanze() throws Exception {
        this.rigaCorrente = this.reader.readLine();
        while (this.rigaCorrente != null && !this.rigaCorrente.endsWith(":")) {
            if (!this.rigaCorrente.trim().isEmpty()) {
                this.builder.addStanza(this.rigaCorrente.trim());
            }
            this.rigaCorrente = this.reader.readLine();
        }
    }

    private void leggiECreaStanzeBuie() throws Exception {
        this.rigaCorrente = this.reader.readLine();
        while (this.rigaCorrente != null && !this.rigaCorrente.endsWith(":")) {
            if (!this.rigaCorrente.trim().isEmpty()) {
                Scanner scanner = new Scanner(this.rigaCorrente);
                if (scanner.hasNext()) {
                    String nomeStanza = scanner.next();
                    String attrezzo = scanner.next();
                    this.builder.addStanzaBuia(nomeStanza, attrezzo);
                }
                scanner.close();
            }
            this.rigaCorrente = this.reader.readLine();
        }
    }

    private void leggiECreaStanzeBloccate() throws Exception {
        this.rigaCorrente = this.reader.readLine();
        while (this.rigaCorrente != null && !this.rigaCorrente.endsWith(":")) {
            if (!this.rigaCorrente.trim().isEmpty()) {
                Scanner scanner = new Scanner(this.rigaCorrente);
                if (scanner.hasNext()) {
                    String nomeStanza = scanner.next();
                    String dirStringa = scanner.next();
                    Direzione direzione = Direzione.valueOf(dirStringa.toUpperCase());
                    String attrezzo = scanner.next();
                    this.builder.addStanzaBloccata(nomeStanza, direzione, attrezzo);
                }
                scanner.close();
            }
            this.rigaCorrente = this.reader.readLine();
        }
    }

    private void leggiECreaStanzeMagiche() throws Exception {
        this.rigaCorrente = this.reader.readLine();
        while (this.rigaCorrente != null && !this.rigaCorrente.endsWith(":")) {
            if (!this.rigaCorrente.trim().isEmpty()) {
                Scanner scanner = new Scanner(this.rigaCorrente);
                if (scanner.hasNext()) {
                    String nomeStanza = scanner.next();
                    int soglia = Integer.parseInt(scanner.next());
                    this.builder.addStanzaMagica(nomeStanza, soglia);
                }
                scanner.close();
            }
            this.rigaCorrente = this.reader.readLine();
        }
    }

    // --- METODI DI LETTURA PERSONAGGI ---

    private void leggiECreaMaghi() throws Exception {
        this.rigaCorrente = this.reader.readLine();
        while (this.rigaCorrente != null && !this.rigaCorrente.endsWith(":")) {
            if (!this.rigaCorrente.trim().isEmpty()) {
                Scanner scanner = new Scanner(this.rigaCorrente);
                if (scanner.hasNext()) {
                    this.builder.addMago(scanner.next(), scanner.next(), scanner.next(), scanner.next(), Integer.parseInt(scanner.next()));
                }
                scanner.close();
            }
            this.rigaCorrente = this.reader.readLine();
        }
    }

    private void leggiECreaCani() throws Exception {
        this.rigaCorrente = this.reader.readLine();
        while (this.rigaCorrente != null && !this.rigaCorrente.endsWith(":")) {
            if (!this.rigaCorrente.trim().isEmpty()) {
                Scanner scanner = new Scanner(this.rigaCorrente);
                if (scanner.hasNext()) {
                    this.builder.addCane(scanner.next(), scanner.next(), scanner.next(), scanner.next(), Integer.parseInt(scanner.next()));
                }
                scanner.close();
            }
            this.rigaCorrente = this.reader.readLine();
        }
    }

    private void leggiECreaStreghe() throws Exception {
        this.rigaCorrente = this.reader.readLine();
        while (this.rigaCorrente != null && !this.rigaCorrente.endsWith(":")) {
            if (!this.rigaCorrente.trim().isEmpty()) {
                Scanner scanner = new Scanner(this.rigaCorrente);
                if (scanner.hasNext()) {
                    this.builder.addStrega(scanner.next(), scanner.next(), scanner.next());
                }
                scanner.close();
            }
            this.rigaCorrente = this.reader.readLine();
        }
    }

    // --- METODI STRUTTURALI (GIA' PRESENTI) ---

    private void leggiECreaEstremi() throws Exception {
        this.rigaCorrente = this.reader.readLine();
        String entrata = this.rigaCorrente.trim();
        this.rigaCorrente = this.reader.readLine();
        String uscita = this.rigaCorrente.trim();
        
        this.builder.addStanzaIniziale(entrata);
        this.builder.addStanzaVincente(uscita);
        
        this.rigaCorrente = this.reader.readLine();
    }

    private void leggiECreaAttrezzi() throws Exception {
        this.rigaCorrente = this.reader.readLine();
        while (this.rigaCorrente != null && !this.rigaCorrente.endsWith(":")) {
            if (!this.rigaCorrente.trim().isEmpty()) {
                Scanner scanner = new Scanner(this.rigaCorrente);
                if (scanner.hasNext()) {
                    this.builder.addAttrezzoAStanza(scanner.next(), Integer.parseInt(scanner.next()), scanner.next());
                }
                scanner.close();
            }
            this.rigaCorrente = this.reader.readLine();
        }
    }

    private void leggiECreaUscite() throws Exception {
        this.rigaCorrente = this.reader.readLine();
        while (this.rigaCorrente != null && !this.rigaCorrente.endsWith(":")) {
            if (!this.rigaCorrente.trim().isEmpty()) {
                Scanner scanner = new Scanner(this.rigaCorrente);
                if (scanner.hasNext()) {
                	String stanzaPartenza = scanner.next();
                	// 1. Leggiamo la direzione come semplice Stringa
                	String dirStringa = scanner.next();
                	// 2. La trasformiamo nel tipo Direzione enumerativo!
                    Direzione direzione = Direzione.valueOf(dirStringa.toUpperCase());
                    String stanzaArrivo = scanner.next();
                	
                    this.builder.addAdiacenza(stanzaPartenza, stanzaArrivo, direzione);
                }
                scanner.close();
            }
            this.rigaCorrente = this.reader.readLine();
        }
    }
}