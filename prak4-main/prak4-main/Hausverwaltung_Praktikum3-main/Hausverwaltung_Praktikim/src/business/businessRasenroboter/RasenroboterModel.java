package business.businessRasenroboter;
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



public class RasenroboterModel {

	


		ArrayList<Rasenroboter> haushaltsroboter= new ArrayList<Rasenroboter>();
		
		
		public static Rasenroboter instance;
		public static RasenroboterModel instancee =null;
		
	//	
//		private Haushaltsroboter haushaltsroboter;
	//
//		public Haushaltsroboter getHaushaltsroboter() {
//			return haushaltsroboter;
//		}
	//
//		public void setHaushaltsroboter(Haushaltsroboter haushaltsroboter) {
//			this.haushaltsroboter = haushaltsroboter;
//		}
	//	
		
		 private RasenroboterModel() {
				super();
		
		 }
		
		 public static RasenroboterModel getInstancee() {
			 
			 if(instancee == null) {
				 
				 instancee= new RasenroboterModel();
				 
				 
			 }
			 
			 
			return instancee;
			
			
		}
		
			
			
		
		public ArrayList<Rasenroboter> getHaushaltsroboter() {
				return haushaltsroboter;
			}
		 
		 
		 public void addHaushaltsroboter(Rasenroboter haushalt) {
			 
			 
			 haushaltsroboter.add(haushalt);
			 
			 
		 }




		 public void leseRasenroboterAusCsvDatei()	throws IOException {
					BufferedReader ein = new BufferedReader(new FileReader("rasen.csv"));
			 		ArrayList<Rasenroboter> ergebnis = new ArrayList<>(); 
					String zeileStr = ein.readLine();
					while(zeileStr != null) {
						String[] zeile = zeileStr.split(";");
			           		ergebnis.add( 
							new Rasenroboter(zeile[0], zeile[1], zeile[2]));
			           		zeileStr = ein.readLine();
					}    
			 		ein.close();
			 		this.haushaltsroboter = ergebnis;
			 	}

		
		 
		 
		 
		 
		 
		





		
		
		

//		 public void leseAustxtDatei(String typ) throws IOException{
//			 
//			 
//			 
//			 ReaderCreatorNammoura rc=new ConcreteCreatorB();
//			 ReaderProductNammoura rp=rc.factoryMethod();
//			 String[] zeile = rp.leseAusDatei();
//			 this.haushaltsroboter.add(new Haushaltsroboter(zeile[0], 
//					 Float.parseFloat(zeile[1]), 
//					 zeile[2], 
//					 zeile[3], 
//					 zeile[4].split("_")));
//	 				rp.schliesseDatei();
//	 	  			notifyObserver();
//			 
//			 
//			 
//			 
//		 }


		
		
		
		
		
	}

	
	
	

