package main;

import gui.RoboteruebersichtNeu.RoboteruebersichtControl;
import gui.roboterubersicht.HaushaltsroboterAnwendungssystem;
import gui.roboterubersicht.HaushaltsroboterControll;
import javafx.application.Application;
import javafx.stage.Stage;

public class Main extends Application {
	
	@Override
	public void start(Stage primaryStage) {
		new HaushaltsroboterControll(primaryStage);
		
		Stage h1=new Stage();
		
		
		new RoboteruebersichtControl(h1);
	}	
	
	public static void main(String[] args){
		launch(args);
	}
}
