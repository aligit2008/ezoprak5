package business.businessHaushaltroboter;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Vector;

import fileCreatorsNammoura.ConcreteCreatorA;
import fileCreatorsNammoura.ConcreteCreatorB;
import fileCreatorsNammoura.ReaderCreatorNammoura;
import fileCreatorsNammoura.ReaderProductNammoura;
import ownUtil.Observable;
import ownUtil.Observer;

public class HaushaltsroboterModel implements ownUtil.Observable {

	ArrayList<Haushaltsroboter> haushaltsroboter= new ArrayList<Haushaltsroboter>();
	
	Vector<Observer> observers = new Vector<Observer>();
	public static HaushaltsroboterModel instance;
	
	
//	
//	private Haushaltsroboter haushaltsroboter;
//
//	public Haushaltsroboter getHaushaltsroboter() {
//		return haushaltsroboter;
//	}
//
//	public void setHaushaltsroboter(Haushaltsroboter haushaltsroboter) {
//		this.haushaltsroboter = haushaltsroboter;
//	}
//	
	

	
	
	
	 public static HaushaltsroboterModel getInstance() {
		 
		 if(instance == null) {
			 
			 instance= new HaushaltsroboterModel();
			 
			 
		 }
		 
		 
		return instance;
		
		
	}
	 private HaushaltsroboterModel() {
		super();
		
		
	}
	public ArrayList<Haushaltsroboter> getHaushaltsroboter() {
			return haushaltsroboter;
		}
	 
	 
	 public void addHaushaltsroboter(Haushaltsroboter haushalt) {
		 
		 
		 this.haushaltsroboter.add(haushalt);
		 
		 
	 }





	public void leseAusDatei(String typ) throws IOException{
		 
		 
		 
		 ReaderCreatorNammoura rc=new ConcreteCreatorA();
		 ReaderProductNammoura rp=rc.factoryMethod();
		 String[] zeile = rp.leseAusDatei();
		 this.haushaltsroboter.add(new Haushaltsroboter(zeile[0], 
				 Float.parseFloat(zeile[1]), 
				 zeile[2], 
				 zeile[3], 
				 zeile[4].split("_")));
  				rp.schliesseDatei();
  	  			
		 notifyObserver();
		 
		 
		 
	 }
	 
	 
	 
	 
	 
	





	public void schreibeHaushaltsroboterInCsvDatei() throws IOException {
		 
		 
		 
		 BufferedWriter aus 
			= new BufferedWriter(new FileWriter("HaushaltsroboterAusgabe.csv", true));
//		aus.write(haushaltsroboter.gibHaushaltsroboterZurueck(';'));
		 
		 for (Haushaltsroboter haushaltsroboter2 : haushaltsroboter) {
			 aus.write(haushaltsroboter2.gibHaushaltsroboterZurueck(';'));
		}
		 
		 
		aus.close();
		 
		 notifyObserver();
		 
		 
	 }
	
	

	 public void leseAustxtDatei(String typ) throws IOException{
		 
		 
		 
		 ReaderCreatorNammoura rc=new ConcreteCreatorB();
		 ReaderProductNammoura rp=rc.factoryMethod();
		 String[] zeile = rp.leseAusDatei();
		 this.haushaltsroboter.add(new Haushaltsroboter(zeile[0], 
				 Float.parseFloat(zeile[1]), 
				 zeile[2], 
				 zeile[3], 
				 zeile[4].split("_")));
 				rp.schliesseDatei();
 	  			notifyObserver();
		 
		 
		 
		 
	 }


	@Override
	public void addObserver(Observer obs) {
		// TODO Auto-generated method stub
		this.observers.addElement(obs);
	}


	@Override
	public void removeObserver(Observer obs) {
		// TODO Auto-generated method stub
		this.observers.remove(obs);
	}


	@Override
	public void notifyObserver() {
		// TODO Auto-generated method stub
		for (Observer observer : observers) {
			observer.update();
		}
	}
	
	
	
	
	
}
