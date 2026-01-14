package fileCreatorsNammoura;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;

public class ConcreteProductBtxt extends ReaderProductNammoura{
	BufferedReader ein;
	
	
	@Override
	public String[] leseAusDatei() throws IOException {
		
		
		ein = new BufferedReader(new FileReader("test.txt"));
	
		
		   String[] erzeile = new String[5];
		   String zeile = ein.readLine();
		   int i = 0;
		   
		   while(i <  erzeile.length) {
			   erzeile[i] = zeile;
			   zeile = ein.readLine() ;
			   i++;
			   
		   }
		
			return erzeile;

		
		
	}

	@Override
	public void schliesseDatei() throws IOException {
		// TODO Auto-generated method stub
		ein.close();
	}

}
