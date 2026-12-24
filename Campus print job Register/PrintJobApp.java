import javafx.application.Application;
import javafx.stage.Stage;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.layout.*;
import javafx.geometry.*;
import java.util.*;
import java.io.*;

public class PrintJobApp extends Application{
	private ArrayList<PrintJob> jobs = new ArrayList<>();

	private Stage stage;
	private Scene scene1;
	private Scene scene2;
	private TextField idField;
	private TextField nameField;
	private TextField pageField;
	private Label statusLabel;
	private TextField filterField;
	private TextArea displayArea;
	private Label countLabel;
	private Label statusLabel2;
	private ComboBox<String> typeBox;

@Override 
	public void start(Stage primaryStage){
		stage = primaryStage;
		createForm1();
		createForm2();
		stage.setTitle("Campus Print Job Register");
		stage.setScene(scene1);
		stage.show();
	}
	private void createForm1(){
		Label Heading = new Label("Form 1: Register Print Job");
		idField = new TextField();
		idField.setPromptText("Enter Job ID");
		nameField = new TextField();
		nameField.setPromptText("Enter Name");
		pageField = new TextField();
		pageField.setPromptText("Enter number of pages");

		ComboBox<String> typeBox = new ComboBox<>();
		typeBox.getItems().addAll("B&W","Colour");
		typeBox.setPromptText("Select Print Type");

		Label nameLabel = new Label("Name");
		Label idLabel = new Label("Job Id"); 
		Label pagesLabel = new Label("Pages");
		Label typeLabel = new Label("Print Type");
		TextArea displayArea1 = new TextArea();
		displayArea1.setEditable(false);
		displayArea1.setText("Ready to add a job");

		GridPane pane = new GridPane();
		pane.setPadding(new Insets(20));
		pane.setVgap(10);
		pane.setHgap(12);
		//pane.setAlignment(Pos.CENTRE);
	
		pane.add(idLabel,0,0);
		pane.add(idField,1,0);
		pane.add(nameLabel,0,1);
		pane.add(nameField,1,1);
		pane.add(pagesLabel,0,2);
		pane.add(pageField,1,2);
		pane.add(typeLabel,0,3);
		pane.add(typeBox,1,3);
		pane.add(displayArea1,0,7,3,2);

		Button add = new Button("Add");
		Button view = new Button("View Jobs");

		add.setOnAction(e->addJobs());
		view.setOnAction(e->{
			//displayJobs();
			stage.setScene(scene2);
	});
		
		pane.add(add,0,5);
		pane.add(view,1,5);
		scene1 = new Scene(pane,450,400);
		

	}
		public void createForm2(){
		Label Heading = new Label("Print Job Records");
		Label filterLabel = new Label("Minimum Charges");
		Button filter = new Button("Filter");
		Button showAll = new Button("Show All");
		Button back = new Button("Back");
		Button save = new Button("Save");
		Button load = new Button("Load Records");
		displayArea = new TextArea();
		displayArea.setEditable(false);
		displayArea.setText("");
		
		countLabel = new Label("Displayed jobs:0");
		Label totalLabel = new Label("Total: Rs. 0");
		statusLabel2 = new Label("Status Ready");

		//filter.setOnAction(e-> filterJobs());
		showAll.setOnAction(e->{
			filterField.clear();
			//displayJobs();
			statusLabel2.setText("Status: Showing all records");
});
		back.setOnAction(e-> stage.setScene(scene1));
		//save.setOnAction(e->(saveJobs()));
		//load.setOnAction(e-> loadJobs());

		GridPane grid = new GridPane();
		grid.setPadding(new Insets(20));
		grid.setHgap(10);
		grid.setVgap(12);
		grid.setAlignment(Pos.CENTER);

		grid.add(filterLabel,0,1);
		grid.add(displayArea,0,2,3,2);
		grid.add(filter,5,1);
		grid.add(showAll,7,1);
		grid.add(back,0,5);
		grid.add(save,0,6);
		grid.add(load,0,7);

	        scene2 = new Scene(grid,450,500);
	}

		public void addJobs(){
			try{

			String id =idField.getText().trim();
			String name = nameField.getText().trim();
			String type = typeBox.getValue();

			if(id.isEmpty() || name.isEmpty() || type== null || pageField.getText().trim().isEmpty()){
				statusLabel.setText("Enter all the details");
				return;
				}
			int pages = Integer.parseInt(pageField.getText().trim());
			if(pages<1 || pages>1000){
				statusLabel.setText("Invalid number of pages");
				return;
				}
			for(PrintJob job: jobs){
				if(job.getJobId().equals(id)){
					statusLabel.setText("Duplicate Id");
					return;
				}
			}
			PrintJob job;
			if(type.equals("B&W")){
				job = new MonoPrintJob(id,name,pages);
		}else{
			job = new ColorPrintJob(id,name,pages);
		}
		jobs.add(job);
		statusLabel.setText("Saved Successfully");
		idField.clear();
		nameField.clear();
		pagesField.clear();
		typeBox.setValue(null);
	
		}catch(IO Exception){
 			statusLabel.setText("Enter valid pages");
	}
}
		public void displayJobs(){
			displayArea.clearAll();
			int count =0;
			int Total =0;
		
			for(PrintJob job: jobs){
				displayArea.appendText(job.toString()+"\n");
		}
			total +=job.getCharges();
			count++;
			countLabel.setText("Displayed Jobs:"+count);

			totalLabel.setText("Total:"+total);
			
	}
		public void filterFields(){
			int minimum = Integer.parseInt(filterField.getText().trim());
			if(minimum<0){
				statusLabel.setText("Enter valid number");
				return;
		}
			ArrayList<PrintJob> filtered = new ArrayList<>();

			for(PrintJob job : jobs){
				if(job.getCharge()>= minimum){
					filtered.add(job);	
			}
		}
			filtered.sort((a,b)-> Integer.compare(b.getCharge(), a.getCharge()));

			displayArea.Clear();
			int total =0;
			
			for(PrintJob job :filtered){
				displayArea.appendText(filtered.tostring()+"\n");
				total += filtered.getCharge();
			}
		
			countLabel.setText(""+filtered.size());
			total.setText(""+total);
	}
			public void save(){
			ObjectOutputStream out = new ObjectOutputStream(new FileInputStream("jobs.dat"));
			out.writeObject(jobs);
			out.close();
			statusLabel("saved Successfully");
	}
			public void loadJobs(){
			ObjectInputStream in = new ObjectInputStream(new FileInputStream("jobs.dat"));
			ArrayList<PrintJob> loaded = (ArrayList<PtintJob>) in.readObject();
			in.close();
			jobs.Clear();
			jobs.addAll(loaded);
			displayJobs();
			
	}
		
		public static void main(String[] args){
			launch(args);
	}
	 
}