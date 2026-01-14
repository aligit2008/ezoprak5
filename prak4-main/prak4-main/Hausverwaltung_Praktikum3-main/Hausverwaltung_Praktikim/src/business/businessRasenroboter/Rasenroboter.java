package business.businessRasenroboter;

public class Rasenroboter {
	
	private String seriennummer;
	private int preis;
	private int maehzeiteinstellung;
	
	public Rasenroboter(String seriennummer, String preis, String maehzeiteinstellung) {
		super();
		this.seriennummer = seriennummer;
		this.preis = Integer.parseInt(preis);
		this.maehzeiteinstellung = Integer.parseInt(maehzeiteinstellung);
	}
	
	public String gibRasenroboterZurueck(char trenner){
  		return this.getSeriennummer() + trenner 
  			+ this.getPreis() + trenner
  		    + this.getMaehzeiteinstellung();
   	}	

	public String getSeriennummer() {
		return seriennummer;
	}

	public void setSeriennummer(String seriennummer) {
		this.seriennummer = seriennummer;
	}

	public int getPreis() {
		return preis;
	}

	public void setPreis(int preis) {
		this.preis = preis;
	}

	public int getMaehzeiteinstellung() {
		return maehzeiteinstellung;
	}

	public void setMaehzeiteinstellung(int maehzeiteinstellung) {
		this.maehzeiteinstellung = maehzeiteinstellung;
	}
}
