package gui.guiRoboterUebersicht;

import business.HaushaltsroboterModel;
import javafx.stage.Stage;
import ownUtil.Observer;
public class RoboteruebersichtControl implements Observer{	
	private RoboteruebersichtView
 		view;
	private HaushaltsroboterModel model;
	public RoboteruebersichtControl(Stage primaryStage){
		this.model = HaushaltsroboterModel.getInstance();
	
		this.view 
		 	= new RoboteruebersichtView(this, primaryStage,
			model);
		this.model.addObserver(this);

	}
	

	@Override
	public void update() {
		view.zeigeHaushaltsroboterAn();			
	}

}
