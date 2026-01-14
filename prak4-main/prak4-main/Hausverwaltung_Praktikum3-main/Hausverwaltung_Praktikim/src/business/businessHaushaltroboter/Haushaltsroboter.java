package business.businessHaushaltroboter;

import java.util.ArrayList;

public class Haushaltsroboter {
	
    private String seriennummer;
    private float preis;
    private String modell;
    private String sensortyp;
    
    
    //private String[] farben;
    private ArrayList<String> Diensleistung;
    
    
    
    public Haushaltsroboter(String seriennummer, float preis, String modell,
    	String sensortyp, String[] farben){
    	this.seriennummer = seriennummer;
      	this.preis = preis;
       	this.modell = modell;
       	this.sensortyp = sensortyp;
       	//this.farben = farben;
       	
    
       	//Sp�ter try and catch
  
       		
       	try {
       		
       		setHausverwaltungAusStringArray(farben);
       		
       	}catch(Exception e) {
       		throw new IllegalArgumentException("Hausreboter d�rfen nicht null sein");
       	}
       		
     
       	
       
    
    
    }

	public String getName() {
		return seriennummer;
	}

	public void setName(String seriennummer) {
		this.seriennummer = seriennummer;
	}

	public float getPreis() {
		return preis;
	}

	public void setPreis(float preis) {
		this.preis = preis;
	}

	public String getModell() {
		return modell;
	}

	public void setModell(String modell) {
		this.modell = modell;
	}

	public String getSensortyp() {
		return sensortyp;
	}

	public void setSensortyp(String sensortyp) {
		this.sensortyp = sensortyp;
	}

	
	/*
	public String[] getFarben() {
		return farben;
	}

	public void setFarben(String[] farben) {
		this.farben = farben;
	}

	*/
	
	public void setHausverwaltungAusStringArray(String[] arr){
		
		this.Diensleistung = new ArrayList<String>();
		
		for(int i = 0; i < arr.length; i++) {
				
				this.Diensleistung.add(arr[i]);
				
				
			}
	}
	
	
	
 	public ArrayList<String> getDiensleistung() {
		return Diensleistung;
	}

	public String getFarbenAlsString(char trenner) {
		String ergebnis = "";
		int i = 0;
		for(i = 0; i < this.getDiensleistung().size() - 1; i++) {
			ergebnis = ergebnis + this.getDiensleistung().get(i) + trenner; 
		}
		return ergebnis	+ this.getDiensleistung().get(i);
	}
	
	public String gibHaushaltsroboterZurueck(char trenner){
  		return this.getName() + trenner  + "\n"
  			+ this.getPreis() + trenner + "\n"
  			+ this.getModell() + trenner + "\n"
  		    + this.getSensortyp() + trenner + "\n"
  		    + this.getFarbenAlsString(trenner) + "\n";
  	}
}

