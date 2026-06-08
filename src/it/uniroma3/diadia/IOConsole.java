package it.uniroma3.diadia;
import java.util.Scanner;

public class IOConsole implements IO {
	
	private Scanner scannerDiLinee;
	
	/**
	 * Nuovo costruttore: lo Scanner ci viene passato dall'esterno (dal main)
	 */
	public IOConsole(Scanner scanner) {
		this.scannerDiLinee = scanner;
	}
	
	@Override
	public void mostraMessaggio(String msg) {
		System.out.println(msg);
	}
	
	@Override
	public String leggiRiga() {
		// Non creiamo né chiudiamo lo scanner qui! Lo usiamo e basta.
		String riga = scannerDiLinee.nextLine();
		return riga;
	}
}