package it.uniroma3.diadia.ambienti;

public class StanzaBuia extends Stanza{
	
	String attrezzoConsenteDiVedere;
	
	public StanzaBuia(String nome) {
		this(nome, "lanterna");
	}
	
	public StanzaBuia(String nome, String attrezzo) {
		super(nome);
		this.attrezzoConsenteDiVedere = attrezzo;
	}
	
	@Override
	public String getDescrizione() {
		if(this.hasAttrezzo(this.attrezzoConsenteDiVedere))
			return super.getDescrizione();
		else
			return "Qui c'è buio pesto";
	}
}
