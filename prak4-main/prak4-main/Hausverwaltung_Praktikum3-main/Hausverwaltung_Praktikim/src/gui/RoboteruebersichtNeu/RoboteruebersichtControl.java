package gui.RoboteruebersichtNeu;

import java.io.IOException;

import business.businessHaushaltroboter.HaushaltsroboterModel;
import business.businessRasenroboter.RasenroboterModel;
import gui.roboterubersicht.HaushaltsroboterView;
import javafx.stage.Stage;

public class RoboteruebersichtControl {
	
	
	
	

	HaushaltsroboterModel hmodel;
	RoboteruebersichtView hview;
	RasenroboterModel     hrasenmodel;
	
	
	public RoboteruebersichtControl(Stage st) {
		
		this.hmodel = HaushaltsroboterModel.getInstance();
		this.hrasenmodel=RasenroboterModel.getInstancee();
		this.hview = new RoboteruebersichtView(this, hmodel, st, hrasenmodel);
		
		
		
		
	}
	

	
	public void leseSporthallenAusCsvDatei(){
		try{
			this.hrasenmodel.leseRasenroboterAusCsvDatei();
		}
		catch(IOException exc){
			this.hview.zeigeFehlermeldungsfensterAn1(
				"IOException beim Lesen von Sporthallen!");
			System.out.println(exc);
		}
		catch(Exception exc){
			this.hview.zeigeFehlermeldungsfensterAn1(
				"Unbekannter Fehler beim Lesen von " + " Sporthallen!");
			System.out.println(exc);
		}
	}

	
	
	
}
