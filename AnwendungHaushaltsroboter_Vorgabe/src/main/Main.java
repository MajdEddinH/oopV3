package main;

import gui.guiHaushaltsRoboter.HaushaltsroboterControl;
import gui.guiRoboterUebersicht.RoboteruebersichtControl;
import javafx.application.Application;
import javafx.stage.Stage;

public class Main extends Application {
	
	@Override
	public void start(Stage primaryStage) {
		new HaushaltsroboterControl(primaryStage);
		Stage fensterStaedtischeEinrichtungen = new Stage();
		new RoboteruebersichtControl(fensterStaedtischeEinrichtungen);

	}	
	
	public static void main(String[] args){
		launch(args);
	}
}
