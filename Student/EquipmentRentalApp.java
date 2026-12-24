import javafx.application.Application;
import javafx.application.Platform;
import javafx.stage.Stage;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.layout.*;
import javafx.geometry.*;
import java.util.Locale;

public class EquipmentRentalApp extends Application {
	
	Stage stage;
	
	TextField nameField;
    	TextField regField;
    	Label studentError;

    	String studentName;
    	String regNumber;

    	TextField equipmentField;
    	TextField rateField;
    	TextField daysField;

    	Label rentalError;

    	Label equipmentLabel;
    	Label daysLabel;
    	Label rateLabel;
    	Label subtotalLabel;
    	Label discountLabel;
    	Label totalLabel;

	Scene scene1,scene2;

@Override
	public void start(Stage stage){
		Stage = stage;
		createscene1();
		createscene2();

			Stage.setTitle("Campus Equipment Rental System");
			Stage.setscene(scene1);
			Stage.show();
	}
	public void createscene1(){
		Label lb1 = new Label("Student Details!");

		Label name = new Label("Student Name:");
		nameField = new TextField();
		nameField.setText("Enter Student name:");

		Label reg = new Label("Registration Number:");
		regField = new TextField();
		regField.setText("Enter registration Number:");

		StudentError = new Label();

		Button next = new Button("Next");
		next.setOnAction(e->{
			if(nameField.getText().isEmpty() || regField.getText().isEmpty()){
				StudentError.setText("Please enter the details");

			}else{
				StudentError(" ");
				Stage.setScene(scene2);
		}
        		VBox root = new VBox(15);
       			root.setPadding(new Insets(25));
        		root.getChildren().addAll(
           		lb1,
            		name,
            		nameField,
            		reg,
            		regField,
            		StudentError,
            		next);

		Scene1=new Scene(root, 500, 400);

		});
	public void createscene2(){
		Label lb2 = new Label("Campus Equipment Rental System");
        	Label studentInfo = new Label();
        	Label equipment = new Label("Equipment Name:");
        	equipmentField = new TextField();
        	equipmentField.setText("Enter equipment");
        	Label rate = new Label("Daily Rate (Rs.):");
        	rateField = new TextField();
        	rateField.setText("Enter rate");
        	Label days = new Label("Rental Days:");
        	daysField = new TextField();
        	daysField.setText("Enter days");

		 Label summary = new Label("Rental Summary");

        	equipmentLabel = new Label("Equipment: ");
        	daysLabel = new Label("Rental Days: ");
        	rateLabel = new Label("Daily Rate: ");
        	subtotalLabel = new Label("Subtotal: ");
        	discountLabel = new Label("Discount: ");
        	totalLabel = new Label("Final Amount: ");

			VBox left = new VBox(12);

        		left.getChildren().addAll(
            		new Label("Rental Inputs"),
            			equipment,
            			equipmentField,
            			rate,
           			rateField,
            			days,
            			daysField );

        		VBox right = new VBox(15);

        		right.getChildren().addAll(
            			summaryHeading,
            			equipmentLabel,
            			daysLabel,
            			rateLabel,
            			subtotalLabel,
            			discountLabel,
            			totalLabel );

			HBox columns = new HBox(40);
			columns.getChildren().addAll(left, right);

			rentalError = new Label();
			Button calculateRental = new Button("Calculate Rental");
			calculateButton.setOnAction(e -> calculateRental());

			Button backButton = new Button("Back");
        		backButton.setOnAction(e -> {
            		nameField.setText(studentName);
           		regField.setText(regNumber);
			stage.setScene(scene1);
        });

       			 Button clearButton = new Button("Clear");
        		 clearButton.setOnAction(e -> clearRental());

       			 Button exitButton = new Button("Exit");
        		 exitButton.setOnAction(e -> Platform.exit());

        		HBox buttons = new HBox(10);

        		buttons.getChildren().addAll(
            			calculateButton,
            			backButton,
            			clearButton,
            			exitButton );

 			VBox root = new VBox(20);

        		root.setPadding(new Insets(25));

        		root.getChildren().addAll(
            			heading,
            			studentInfo,
            			columns,
            			rentalError,
            			buttons);

        		scene2 = new Scene(root, 850, 550);
    }
public void calculateRental() {

        clearSummary();
		if (equipment.isEmpty()) {

                rentalError.setText("Enter equipment name.");
                return;
            }
            double rate = Double.parseDouble(
                rateField.getText() );

            int days = Integer.parseInt(
                daysField.getText().trim()
            );
            if (!Double.isFinite(rate) || rate <= 0) {
                rentalError.setText(
                    "Daily rate must be positive and finite."
                );

                return;
            }
            if (days <= 0) {
                rentalError.setText(
                    "Rental days must be a positive whole number."
                );

                return;
            }
            Rental rental = new Rental(
                studentName,
                equipment,
                days,
                rate
            );




}
}
	
 	public static void main(String[] args) {

        launch(args);
    }

}

