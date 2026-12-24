import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.layout.VBox;
import javafx.geometry.Pos;

public class Homeview{
	private MainApp app;
	private Button new;
	private Button view;
	private Button exit;

	public Homeview(MainApp app){
		this.app = app;
		
		new = new Button("New Enrollment");
		view = new Button("View Records");
		exit = new Button("Exit");

		new.setOnAction(e-> app.showForm());
		view.setOnAction(e-> app.showRecords());
		exit.setOnAction(e-> System.exit(0));
	}
	public Scene getScene(){
		Label title = new Label("Course Enrollment System");
		VBox layout = new VBox(20, title, new,view,exit);
	return new Scene(layout,500,400);
	}
}