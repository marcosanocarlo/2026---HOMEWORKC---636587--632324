package it.uniroma3.diadia.ambienti;

import it.uniroma3.diadia.attrezzi.Attrezzo;
import java.util.HashMap;
import java.util.Map;

public class Labirinto {
	private Stanza entrata;
	private Stanza uscita;
	
	
	private Labirinto() {
		
	}
	
	public Stanza getUscita() {
		return this.uscita;
	}
	
	public void setUscita(Stanza uscita) {
		this.uscita = uscita;
	}
	
	public Stanza getEntrata(){
		return this.entrata;
	}
	
	public void setEntrata(Stanza entrata) {
		this.entrata = entrata;
	}
	
	/**
	 * Factory Method statico e pubblico.
	 * È la porta d'ingresso per costruire un labirinto
	 */
	public static LabirintoBuilder newBuilder() {
		return new LabirintoBuilder();
	}
	
	/**
	 * Classe che implementa il design pattern Builder per facilitare
	 * la creazione di oggetti Labirinto complessi.
	 */
	public static class LabirintoBuilder {
		private Labirinto labirinto;
		// Usiamo una mappa d'appoggio per trovare velocemente le stanze create tramite il loro nome
		private Map<String, Stanza> nome2stanza;
		// Teniamo traccia dell'ultima stanza aggiunta per potervi inserire eventuali attrezzi
		private Stanza ultimaStanzaAggiunta;
		
		public LabirintoBuilder() {
			this.labirinto = new Labirinto();
			this.nome2stanza = new HashMap<>();
		}
		
		/**
	     * Ritorna il labirinto finalmente costruito.
	     */
		public Labirinto getLabirinto() {
			return this.labirinto;
		}
		
		/**
	     * Aggiunge una stanza iniziale e la memorizza.
	     */
		public LabirintoBuilder addStanzaIniziale(String nomeStanza) {
			Stanza iniziale = new Stanza(nomeStanza);
			this.labirinto.setEntrata(iniziale);
			this.memorizzaStanza(iniziale);
			return this;
		}
		
		public LabirintoBuilder addStanzaVincente(String nomeStanza) {
			Stanza vincente = new Stanza(nomeStanza);
			this.labirinto.setUscita(vincente);
			this.memorizzaStanza(vincente);
			return this;
		}
		
		/**
	     * Aggiunge una stanza normale.
	     */
		public LabirintoBuilder addStanza(String nomeStanza) {
			Stanza stanza = new Stanza(nomeStanza);
			this.memorizzaStanza(stanza);
			return this;
		}
		
		/**
	     * Aggiunge un attrezzo all'ULTIMA stanza aggiunta.
	     */
		public LabirintoBuilder addAttrezzo(String nomeAttrezzo, int peso) {
			if(this.ultimaStanzaAggiunta != null) {
				Attrezzo attrezzo = new Attrezzo(nomeAttrezzo, peso);
				this.ultimaStanzaAggiunta.addAttrezzo(attrezzo);
			}
			return this;
		}
		
		/**
	     * Imposta un'adiacenza tra due stanze precedentemente create.
	     */
		public LabirintoBuilder addAdiacenza(String stanzaPartenza, String stanzaArrivo, Direzione direzione) {
			// Recuperiamo le stanze reali dalla nostra mappa d'appoggio
			Stanza partenza = this.nome2stanza.get(stanzaPartenza);
			Stanza arrivo = this.nome2stanza.get(stanzaArrivo);
			
			if(partenza != null && arrivo != null) {
				partenza.impostaStanzaAdiacente(direzione, arrivo);
			}
			return this;
		}
		
		// --- Metodi di espansione per le stanze speciali ---
		
		public LabirintoBuilder addStanzaMagica(String nomeStanza, int soglia) {
			Stanza stanza = new StanzaMagica(nomeStanza, soglia);
			this.memorizzaStanza(stanza);
			return this;
		}
		
		public LabirintoBuilder addStanzaBuia(String nomeStanza, String attrezzoPerVedere) {
	        Stanza stanza = new StanzaBuia(nomeStanza, attrezzoPerVedere);
	        this.memorizzaStanza(stanza);
	        return this;
	    }

	    public LabirintoBuilder addStanzaBloccata(String nomeStanza, Direzione direzioneBloccata, String attrezzoSbloccante) {
	        Stanza stanza = new StanzaBloccata(nomeStanza, direzioneBloccata, attrezzoSbloccante);
	        this.memorizzaStanza(stanza);
	        return this;
	    }
	    
	    /**
	     * Metodo di supporto privato per evitare duplicazioni di codice.
	     * Salva la stanza nella mappa e aggiorna il riferimento all'ultima stanza.
	     */
	    private void memorizzaStanza(Stanza stanza) {
	    	this.ultimaStanzaAggiunta = stanza;
	    	this.nome2stanza.put(stanza.getNome(), stanza); 
	    }
	    
	    public LabirintoBuilder addAttrezzoAStanza(String nomeAttrezzo, int peso, String nomeStanza) {
	        Stanza stanza = this.nome2stanza.get(nomeStanza);
	        if (stanza != null) {
	            stanza.addAttrezzo(new Attrezzo(nomeAttrezzo, peso));
	        }
	        return this;
	    }
	    
	    public LabirintoBuilder addMago(String nomeStanza, String nomeMago, String presentazione, String nomeAttrezzo, int peso) {
	        Stanza stanza = this.nome2stanza.get(nomeStanza);
	        if (stanza != null) {
	            stanza.setPersonaggio(new it.uniroma3.diadia.personaggi.Mago(nomeMago, presentazione, new Attrezzo(nomeAttrezzo, peso)));
	        }
	        return this;
	    }

	    public LabirintoBuilder addCane(String nomeStanza, String nomeCane, String presentazione, String nomeAttrezzo, int peso) {
	        Stanza stanza = this.nome2stanza.get(nomeStanza);
	        if (stanza != null) {
	            stanza.setPersonaggio(new it.uniroma3.diadia.personaggi.Cane(nomeCane, presentazione, new Attrezzo(nomeAttrezzo, peso)));
	        }
	        return this;
	    }

	    public LabirintoBuilder addStrega(String nomeStanza, String nomeStrega, String presentazione) {
	        Stanza stanza = this.nome2stanza.get(nomeStanza);
	        if (stanza != null) {
	            stanza.setPersonaggio(new it.uniroma3.diadia.personaggi.Strega(nomeStrega, presentazione));
	        }
	        return this;
	    }
	}
}
