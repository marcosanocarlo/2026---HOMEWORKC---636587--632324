package it.uniroma3.diadia.giocatore;

import it.uniroma3.diadia.Configuratore;
import it.uniroma3.diadia.attrezzi.Attrezzo;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.List;
import java.util.Set;
import java.util.SortedSet;
import java.util.TreeSet;

public class Borsa {
	
	private Map<String, Attrezzo> attrezzi;
	private int pesoMax;
	
	public Borsa() {
		this(Configuratore.getPesoMax());
	}
	
	public Borsa(int pesoMax) {
		this.pesoMax = pesoMax;
		this.attrezzi = new HashMap<>();
	}
	
	public boolean addAttrezzo(Attrezzo attrezzo) {
		if (this.getPeso() + attrezzo.getPeso() > this.getPesoMax()) {
			return false;
		}
		// Aggiungiamo alla mappa: la chiave è il nome (String), il valore è l'Attrezzo
		this.attrezzi.put(attrezzo.getNome(), attrezzo);
		return true;
	}
	
	public int getPesoMax() {
		return pesoMax;
	}
	
	
	public Collection<Attrezzo> getAttrezzi() {
		// values() restituisce tutti gli oggetti Attrezzo salvati nella Mappa
		return this.attrezzi.values();
	}
	
	public Attrezzo getAttrezzo(String nomeAttrezzo) {
		// Chiediamo direttamente alla mappa di darci il valore associato a quel nome
		return this.attrezzi.get(nomeAttrezzo);
	}

	public int getPeso() {
		int peso = 0;
		for (Attrezzo a: this.attrezzi.values()) {
			peso = peso + a.getPeso();
		}

		return peso;
	}
	
	public boolean isEmpty() {
		return this.attrezzi.isEmpty();
	}
	
	public boolean hasAttrezzo(String nomeAttrezzo) {
		// La mappa controlla istantaneamente se esiste quella chiave
		return this.attrezzi.containsKey(nomeAttrezzo);
	}
	
	public Attrezzo removeAttrezzo(String nomeAttrezzo) {
		// remove() della mappa cerca la chiave, rimuove l'elemento e te lo restituisce
		return this.attrezzi.remove(nomeAttrezzo);
	}
	
	public List<Attrezzo> getContenutoOrdinatoPerPeso() {
		// 1. Creiamo una lista vuota e ci versiamo dentro tutti gli attrezzi della mappa
		List<Attrezzo> risultato = new ArrayList<>(this.attrezzi.values());
		
		// 2. Usiamo un Comparator per spiegare a Java come ordinarli
		risultato.sort(new Comparator<Attrezzo>() {
			@Override
			public int compare(Attrezzo a1, Attrezzo a2) {
				// Prima confrontiamo i pesi
				int differenzaPeso = a1.getPeso() - a2.getPeso();
				if(differenzaPeso != 0) {
					return differenzaPeso; // Se hanno pesi diversi, abbiamo finito
				}
				// Se hanno lo stesso peso, confrontiamo i nomi in ordine alfabetico
				return a1.getNome().compareTo(a2.getNome());
			}
		});
		return risultato;
	}
	
	public SortedSet<Attrezzo> getContenutoOrdinatoPerNome(){
		// 1. Creiamo un TreeSet fornendogli la regola: ordina per nome
		SortedSet<Attrezzo> risultato = new TreeSet<>(new Comparator<Attrezzo>() {
			@Override
			public int compare(Attrezzo a1, Attrezzo a2) {
				return a1.getNome().compareTo(a2.getNome());
			}
		});
		
		// 2. Aggiungiamo gli attrezzi (si ordineranno magicamente da soli!)
		risultato.addAll(this.attrezzi.values());
		
		return risultato;
	}
	
	public Map<Integer, Set<Attrezzo>> getContenutoRaggruppatoPerPeso(){
		Map<Integer, Set<Attrezzo>> risultato = new HashMap<>();
		
		for(Attrezzo a: this.attrezzi.values()) {
			int peso = a.getPeso();
			
			// Se non esiste ancora una "scatola" per questo peso, la creiamo!
			if(!risultato.containsKey(peso)) {
				risultato.put(peso,  new HashSet<>());
			}
			// Prendiamo la scatola corrispondente al peso e ci infiliamo l'attrezzo
			risultato.get(peso).add(a);
		}
		return risultato;
	}
	
	public SortedSet<Attrezzo> getSortedSetOrdinatoPerPeso(){
		//Si forma il TreeSet passandogli la regola di ordinamento
		SortedSet<Attrezzo> risultato = new TreeSet<>(new Comparator<Attrezzo>() {
			@Override
			public int compare(Attrezzo a1, Attrezzo a2) {
				// 1. Prima confrontiamo i pesi
				int differenzaPeso = a1.getPeso() - a2.getPeso();
				if(differenzaPeso != 0) {
					return differenzaPeso; // Se i pesi sono diversi, basta questo
				}
				// 2. Se i pesi sono UGUALI, spareggiamo con il nome!
                // (Questo evita che il Set consideri l'oggetto un duplicato e lo scarti)
				return a1.getNome().compareTo(a2.getNome());
			}
		});
		// Riversiamo tutti gli attrezzi della borsa nel TreeSet, che si ordinerà da solo
		risultato.addAll(this.attrezzi.values());
		
		return risultato;
	}
	
	@Override
	public String toString() {
		StringBuilder s = new StringBuilder();

		if (!this.isEmpty()) {
			s.append("Contenuto borsa ("+this.getPeso()+"kg/"+this.getPesoMax()+"kg): ");
			
			// Usiamo il nuovo metodo per mostrare gli attrezzi ordinati dal più leggero al più pesante!
			List<Attrezzo> ordinati = this.getContenutoOrdinatoPerPeso();
			for (Attrezzo a: ordinati) {
				s.append(a.toString() + " ");
			}
		}
		else {
			s.append("Borsa vuota");
		}
		return s.toString();
	}
}