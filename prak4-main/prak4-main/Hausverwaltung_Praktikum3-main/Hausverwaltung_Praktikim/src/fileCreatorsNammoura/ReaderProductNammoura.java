package fileCreatorsNammoura;

import java.io.IOException;

public abstract class ReaderProductNammoura {

	
	public abstract String[] leseAusDatei() throws IOException;
	
	
	public abstract void schliesseDatei() throws IOException;
	
	
}
