package gui.RoboteruebersichtNeu;

import business.businessHaushaltroboter.Haushaltsroboter;
import business.businessHaushaltroboter.HaushaltsroboterModel;
import business.businessRasenroboter.Rasenroboter;
import business.businessRasenroboter.RasenroboterModel;
import gui.roboterubersicht.HaushaltsroboterControll;
import javafx.event.ActionEvent;
import javafx.event.EventHandler;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.TextArea;
import javafx.scene.control.Alert.AlertType;
import javafx.scene.layout.Pane;
import javafx.scene.text.Font;
import javafx.stage.Stage;
import ownUtil.MeldungsfensterAnzeiger;
import ownUtil.Observer;

public class RoboteruebersichtView implements Observer{

	
	
	RoboteruebersichtControl hcontroll;
	HaushaltsroboterModel hmodel;
	RasenroboterModel hrasenmodel;
	
	
	 private Pane pane     					= new  Pane();
	 private Label lblAnzeige	 	    	= new Label("Anzeige");
	 private TextArea txtAnzeige			= new TextArea();
	 private Button btnAnzeige 		 		= new Button("Anzeige");
	 
	 
	 private Label lblAnzeigera   	 	    	= new Label("Anzeige Rasenroboter");
	 private TextArea txtAnzeigera  			= new TextArea();
	 private Button btnAnzeigera 		 		= new Button("csv");
	 
	 
	 //-------Ende Attribute der grafischen Oberflaeche-------
	 
	 
	 
	 
	 public RoboteruebersichtView(RoboteruebersichtControl hcontroll, HaushaltsroboterModel hmodel,Stage primaryStage,RasenroboterModel hrasenmodel) {
			
			this.hcontroll = hcontroll;
			this.hmodel = hmodel;
			this.hrasenmodel=hrasenmodel;
			
			Scene scene = new Scene(this.pane, 700, 340);
	    	primaryStage.setScene(scene);
	    	primaryStage.setTitle("Verwaltung von Haushaltsrobotern");
	    	primaryStage.show();
	    	this.initKomponenten();
	    	this.initKomponentenra();
			this.initListener();
			
			this.initListenerra();
			
			
			
			this.hmodel.addObserver(this);
			
			
			
			
			
		}
		
	 private void initKomponenten(){
		 
		 Font font = new Font("Arial", 24); 
		 lblAnzeige.setLayoutX(400);
	    	lblAnzeige.setLayoutY(40);
	      	lblAnzeige.setFont(font);
	       	lblAnzeige.setStyle("-fx-font-weight: bold;"); 
		 
	     	pane.getChildren().addAll( lblAnzeige);
	     	
	     	
	     	
	     	
	     	 txtAnzeige.setEditable(false);
	      	txtAnzeige.setLayoutX(400);
	     	txtAnzeige.setLayoutY(90);
	      	txtAnzeige.setPrefWidth(270);
	     	txtAnzeige.setPrefHeight(185);
	        	pane.getChildren().add(txtAnzeige); 
		 
	        	
	        	
	        	
	        	  btnAnzeige.setLayoutX(400);
	              btnAnzeige.setLayoutY(290);
	              pane.getChildren().addAll( btnAnzeige); 
		 
	 }
	 
	 
	 private void initKomponentenra(){
		 
		 Font font = new Font("Arial", 24); 
		 lblAnzeigera.setLayoutX(20);
	    	lblAnzeigera.setLayoutY(40);
	      	lblAnzeigera.setFont(font);
	       	lblAnzeigera.setStyle("-fx-font-weight: bold;"); 
		 
	     	pane.getChildren().addAll( lblAnzeigera);
	     	
	     	
	     	
	     	
	     	 txtAnzeigera.setEditable(false);
	      	txtAnzeigera.setLayoutX(20);
	     	txtAnzeigera.setLayoutY(90);
	      	txtAnzeigera.setPrefWidth(270);
	     	txtAnzeigera.setPrefHeight(185);
	        	pane.getChildren().add(txtAnzeigera); 
		 
	        	
	        	
	        	
	        	  btnAnzeigera.setLayoutX(20);
	              btnAnzeigera.setLayoutY(290);
	              pane.getChildren().addAll( btnAnzeigera); 
		 
	 }
	 
	 
	 private void initListener() {
		 
		 
		 
		 btnAnzeige.setOnAction(new EventHandler<ActionEvent>() {
		    	@Override
		        public void handle(ActionEvent e) {
		           
		    		hmodel.notifyObserver();
		        } 
	   	    });
		 
		 
		 
		 
		 
		 
		 
	 }
	 
	 
	 private void initListenerra() {
		 
		 
		 
		 btnAnzeigera.setOnAction(new EventHandler<ActionEvent>() {
		    	@Override
		        public void handle(ActionEvent e) {
		            
		    		zeigerasenroboterAn();
		        } 
	   	    });
		 
		 
		 
		 
		 
		 
		 
	 }
	 
	 void zeigeFehlermeldungsfensterAn1(String meldung){
	    	new MeldungsfensterAnzeiger(AlertType.ERROR,"Fehler", meldung).zeigeMeldungsfensterAn();
 	}

	private void zeigerasenroboterAn(){
		hcontroll.leseSporthallenAusCsvDatei();
 	 	if(hrasenmodel.getHaushaltsroboter().size() > 0){
 			StringBuffer text = new StringBuffer();
 			for(Rasenroboter sh: hrasenmodel.getHaushaltsroboter()) {
 				text.append(sh.gibRasenroboterZurueck(' ') + "\n");
 			}
 			this.txtAnzeigera.setText(text.toString());
 		}
 		else{
 			zeigeInformationsfensterAn(
			    "Es gibt keine Sporthalle in der csv-Datei!");
 		}
	}	


	 
	 
	 
	 
	 
	 private void zeigeHaushaltsroboterAn(){
		  	if (hmodel.getHaushaltsroboter().size() > 0) {
		          StringBuffer text = new StringBuffer();

		          for (Haushaltsroboter h1 : hmodel.getHaushaltsroboter()) {
		              text.append(h1.gibHaushaltsroboterZurueck(';') + "\n");
		              this.txtAnzeige.setText(text.toString());
		          }
		      } else {
		          zeigeInformationsfensterAn("Bisher wurde1 keine  aufgenommen!");
		      }
		} 
		
		
		
	   public void zeigeInformationsfensterAn(String meldung){
	    	new MeldungsfensterAnzeiger(AlertType.INFORMATION,
	    		"Information", meldung).zeigeMeldungsfensterAn();
	    }	
	    
	    void zeigeFehlermeldungsfensterAn(String meldung){
	       	new MeldungsfensterAnzeiger(AlertType.ERROR,
	        	"Fehler", meldung).zeigeMeldungsfensterAn();
	    }

		@Override
		public void update() {
			// TODO Auto-generated method stub
		  	if (hmodel.getHaushaltsroboter().size() > 0) {
		          StringBuffer text = new StringBuffer();

		          for (Haushaltsroboter h1 : hmodel.getHaushaltsroboter()) {
		              text.append(h1.gibHaushaltsroboterZurueck(' ') + "\n");
		              this.txtAnzeige.setText(text.toString());
		          }
		      } else {
		          zeigeInformationsfensterAn("Bisher wurde1 keine Fahrrad aufgenommen!");
		      }
		} 
		}
		
	 

