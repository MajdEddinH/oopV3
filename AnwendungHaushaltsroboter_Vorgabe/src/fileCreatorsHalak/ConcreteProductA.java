package fileCreatorsHalak;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;

public class ConcreteProductA extends ReaderProductHalak {

	private BufferedReader ein;

	public ConcreteProductA() throws IOException {
		this.ein = new BufferedReader(new FileReader("Haushaltsroboter.csv"));
	}

	@Override
	public String[] leseAusDatei() throws IOException {
		String[] ergebnisZeile = new String[5];
		String zeile = this.ein.readLine();
		ergebnisZeile = zeile.split(";");
		return ergebnisZeile;
	}

	@Override
	public void schliesseDatei() throws IOException {
		this.ein.close();
	}
}