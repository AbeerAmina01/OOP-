
import javafx.application.Application;
import javafx.application.Platform;
import javafx.stage.Stage;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.layout.*;
import javafx.geometry.*;

public class EquipmentRentalApp extends Application {

    Stage stage;

    // Form 1
    TextField nameField;
    TextField regField;
    Label studentError;

    // Form 2
    TextField equipmentField;
    TextField rateField;
    TextField daysField;

    Label studentInfo;
    Label rentalError;

    Label equipmentSummary;
    Label daysSummary;
    Label rateSummary;
    Label subtotalSummary;
    Label discountSummary;
    Label totalSummary;

    // Two scenes
    Scene scene1;
    Scene scene2;

    @Override
    public void start(Stage primaryStage) {

        stage = primaryStage;

        createForm1();
        createForm2();

        stage.setTitle("Campus Equipment Rental System");
        stage.setScene(scene1);
        stage.setWidth(750);
        stage.setHeight(550);
        stage.show();
    }

    // FORM 1: STUDENT DETAILS

    private void createForm1() {

        GridPane grid = new GridPane();

        grid.setPadding(new Insets(25));
        grid.setVgap(12);
        grid.setHgap(10);
        grid.setAlignment(Pos.CENTER);

        Label heading = new Label("Campus Rental System");

        Label nameLabel = new Label("Student Name:");

        nameField = new TextField();
        nameField.setPromptText("Enter Student Name");

        Label regLabel = new Label("Registration Number:");

        regField = new TextField();
        regField.setPromptText("Enter Registration Number");

        studentError = new Label();

        Button next = new Button("Next");

        next.setOnAction(event -> {

            String name = nameField.getText().trim();
            String reg = regField.getText().trim();

            if (name.isEmpty() || reg.isEmpty()) {

                studentError.setText(
                    "Please enter both student details."
                );

                return;
            }

            studentInfo.setText(
                "Student: " + name +
                " | Registration: " + reg
            );

            studentError.setText("");

            stage.setScene(scene2);
        });

        grid.add(heading, 0, 0);

        grid.add(nameLabel, 0, 1);
        grid.add(nameField, 0, 2);

        grid.add(regLabel, 0, 3);
        grid.add(regField, 0, 4);

        grid.add(studentError, 0, 5);
        grid.add(next, 0, 6);

        scene1 = new Scene(grid, 750, 550);
    }


    // FORM 2: EQUIPMENT RENTAL

    private void createForm2() {

        GridPane maingrid = new GridPane();

        maingrid.setPadding(new Insets(20));
        maingrid.setVgap(25);
        maingrid.setHgap(20);

        Label heading = new Label(
            "Equipment Rental System"
        );

        studentInfo = new Label();

        // INPUT GRID

        GridPane input = new GridPane();

        input.setVgap(12);
        input.setHgap(10);

        Label inputHeading = new Label("Rental Inputs");

        Label equipmentLabel = new Label("Equipment Name:");

        equipmentField = new TextField();
        equipmentField.setPromptText("Enter Equipment");

        Label rateLabel = new Label("Rate:");

        rateField = new TextField();
        rateField.setPromptText("Enter Daily Rate");

        Label daysLabel = new Label("Days:");

        daysField = new TextField();
        daysField.setPromptText("Enter Days");

        input.add(inputHeading, 0, 0, 2, 1);

        input.add(equipmentLabel, 0, 1);
        input.add(equipmentField, 1, 1);

        input.add(rateLabel, 0, 2);
        input.add(rateField, 1, 2);

        input.add(daysLabel, 0, 3);
        input.add(daysField, 1, 3);


        // SUMMARY GRID

        GridPane summary = new GridPane();

        summary.setVgap(12);
        summary.setHgap(10);

        Label summaryHeading = new Label("Rental Summary");

        equipmentSummary = new Label("-");
        daysSummary = new Label("-");
        rateSummary = new Label("-");
        subtotalSummary = new Label("-");
        discountSummary = new Label("-");
        totalSummary = new Label("-");

        summary.add(summaryHeading, 0, 0, 2, 1);

        summary.add(new Label("Equipment:"), 0, 1);
        summary.add(equipmentSummary, 1, 1);

        summary.add(new Label("Rental Days:"), 0, 2);
        summary.add(daysSummary, 1, 2);

        summary.add(new Label("Daily Rate:"), 0, 3);
        summary.add(rateSummary, 1, 3);

        summary.add(new Label("Sub Total:"), 0, 4);
        summary.add(subtotalSummary, 1, 4);

        summary.add(new Label("Discount:"), 0, 5);
        summary.add(discountSummary, 1, 5);

        summary.add(new Label("Final Amount:"), 0, 6);
        summary.add(totalSummary, 1, 6);


        // BUTTONS

        rentalError = new Label();

        Button calculateButton =
            new Button("Calculate Rental");

        Button clearButton = new Button("Clear");

        Button backButton = new Button("Back");

        Button exitButton = new Button("Exit");


        calculateButton.setOnAction(
            event -> calculateRental()
        );

        backButton.setOnAction(event -> {
            stage.setScene(scene1);
        });

        clearButton.setOnAction(
            event -> clearRentalForm()
        );

        exitButton.setOnAction(
            event -> Platform.exit()
        );


        // ADD COMPONENTS TO MAIN GRID

        maingrid.add(heading, 0, 0, 2, 1);

        maingrid.add(studentInfo, 0, 1, 2, 1);

        maingrid.add(input, 0, 2);

        maingrid.add(summary, 1, 2);

        maingrid.add(rentalError, 0, 3, 2, 1);

        maingrid.add(calculateButton, 0, 4);

        maingrid.add(backButton, 1, 4);

        maingrid.add(clearButton, 0, 5);

        maingrid.add(exitButton, 1, 5);

        scene2 = new Scene(maingrid, 750, 550);
    }


    // CALCULATE RENTAL

    private void calculateRental() {

        clearSummary();

        try {

            String equipment =
                equipmentField.getText().trim();

            double rate = Double.parseDouble(
                rateField.getText().trim()
            );

            int days = Integer.parseInt(
                daysField.getText().trim()
            );


            if (equipment.isEmpty()) {

                rentalError.setText(
                    "Equipment name cannot be empty."
                );

                return;
            }

            if (!Double.isFinite(rate) || rate <= 0) {

                rentalError.setText(
                    "Daily rate must be a positive number."
                );

                return;
            }

            if (days <= 0) {

                rentalError.setText(
                    "Rental days must be a positive whole number."
                );

                return;
            }


            String student = nameField.getText().trim();

            Rental rental = new Rental(
                student,
                equipment,
                days,
                rate
            );


            equipmentSummary.setText(equipment);

            daysSummary.setText(
                String.valueOf(days)
            );

            rateSummary.setText(
                String.format("%.2f", rate)
            );

            subtotalSummary.setText(
                String.format("%.2f", rental.calculateSubtotal())
            );

            discountSummary.setText(
                String.format("%.2f", rental.calculateDiscount())
            );

            totalSummary.setText(
                String.format("%.2f", rental.calculateTotal())
            );

            rentalError.setText("");

        }

        catch (NumberFormatException e) {

            rentalError.setText(
                "Please enter valid numeric values."
            );
        }
    }


    // CLEAR SUMMARY

    private void clearSummary() {

        equipmentSummary.setText("-");
        daysSummary.setText("-");
        rateSummary.setText("-");
        subtotalSummary.setText("-");
        discountSummary.setText("-");
        totalSummary.setText("-");
    }


    // CLEAR RENTAL FORM

    private void clearRentalForm() {

        equipmentField.clear();
        rateField.clear();
        daysField.clear();

        clearSummary();

        rentalError.setText("");
    }


    public static void main(String[] args) {

        launch(args);
    }
}

