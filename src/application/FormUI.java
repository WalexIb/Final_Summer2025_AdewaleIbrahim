package application;

import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.control.*;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.*;

public class FormUI {

    // --- Form fields ---
    public TextField fullNameField = new TextField();
    public TextField addressField = new TextField();
    public TextField contactField = new TextField();
    public TextField emailField = new TextField();

    public ComboBox<String> educationBox = new ComboBox<>();

    public RadioButton male = new RadioButton("Male");
    public RadioButton female = new RadioButton("Female");
    public RadioButton other = new RadioButton("Other");
    public ToggleGroup genderGroup = new ToggleGroup();

    public DatePicker dateAvailable = new DatePicker();
    public TextField desiredPosition = new TextField();
    public TextField salaryField = new TextField();

    public RadioButton legalYes = new RadioButton("Yes");
    public RadioButton legalNo = new RadioButton("No");
    public ToggleGroup legalGroup = new ToggleGroup();

    public RadioButton relYes = new RadioButton("Yes");
    public RadioButton relNo = new RadioButton("No");
    public ToggleGroup relativesGroup = new ToggleGroup();

    public TextField explainField = new TextField();

    public Button submitBtn = new Button("Submit Application");

    public FormUI() {

        // ComboBox data
        educationBox.getItems().addAll("Masters", "Bachelors", "College Diploma");

        // Toggle Groups
        male.setToggleGroup(genderGroup);
        female.setToggleGroup(genderGroup);
        other.setToggleGroup(genderGroup);

        legalYes.setToggleGroup(legalGroup);
        legalNo.setToggleGroup(legalGroup);

        relYes.setToggleGroup(relativesGroup);
        relNo.setToggleGroup(relativesGroup);

        // --- Submit button action ---
        submitBtn.setOnAction(e -> {
            if (FormValidator.validateAndSave(this)) {
                clearForm();
            }
        });
    }

    public BorderPane createContent() {

        // ------------------ HEADER ------------------
        ImageView logo;

        try {
            logo = new ImageView(new Image(getClass().getResourceAsStream("/companylogo.png")));
            logo.setFitWidth(50);
            logo.setPreserveRatio(true);
        } catch (Exception e) {
            System.out.println("Logo not found!");
            logo = new ImageView();
        }

        Label company = new Label("Adedas Company");
        company.setStyle("-fx-font-size: 16px; -fx-font-weight: bold;");

        HBox logoBox = new HBox(10, logo, company);
        logoBox.setAlignment(Pos.CENTER_LEFT);
        logoBox.setPadding(new Insets(15));
        logoBox.setStyle("-fx-background-color: white;");

        // Title right side
        Label title = new Label("Employment Application");
        title.setStyle("-fx-font-size: 26px; -fx-font-weight: bold; -fx-text-fill: white;");

        HBox titleBox = new HBox(title);
        titleBox.setAlignment(Pos.CENTER_RIGHT);
        titleBox.setPadding(new Insets(15));
        titleBox.setStyle("-fx-background-color: black;");

        Region spacer = new Region();
        HBox.setHgrow(spacer, Priority.ALWAYS);

        HBox header = new HBox(logoBox, spacer, titleBox);
        header.setStyle("-fx-border-color: black; -fx-border-width: 0 0 2 0;");
        header.setPrefHeight(80);


        // ------------------ PERSONAL INFO ------------------
        Label personalLbl = new Label("Personal Information");
        personalLbl.setStyle("-fx-background-color: black; -fx-text-fill: white; -fx-padding: 5 10;");

        GridPane personalGrid = new GridPane();
        personalGrid.setPadding(new Insets(20));
        personalGrid.setHgap(15);
        personalGrid.setVgap(15);

        personalGrid.add(new Label("Full Name:"), 0, 0);
        personalGrid.add(fullNameField, 1, 0);

        personalGrid.add(new Label("Current Address:"), 0, 1);
        personalGrid.add(addressField, 1, 1);

        personalGrid.add(new Label("Contact Number:"), 0, 2);
        personalGrid.add(contactField, 1, 2);

        personalGrid.add(new Label("Email Address:"), 2, 2);
        personalGrid.add(emailField, 3, 2);

        personalGrid.add(new Label("Highest Educational Attainment:"), 0, 3);
        personalGrid.add(educationBox, 1, 3);

        personalGrid.add(new Label("Gender:"), 2, 3);
        personalGrid.add(new HBox(10, male, female, other), 3, 3);

        VBox personalSection = new VBox(5, personalLbl, personalGrid);


        // ------------------ EMPLOYMENT INFO ------------------
        Label employmentLbl = new Label("Employment Eligibility");
        employmentLbl.setStyle("-fx-background-color: black; -fx-text-fill: white; -fx-padding: 5 10;");

        GridPane empGrid = new GridPane();
        empGrid.setPadding(new Insets(20));
        empGrid.setHgap(15);
        empGrid.setVgap(15);

        empGrid.add(new Label("Date Available:"), 0, 0);
        empGrid.add(dateAvailable, 1, 0);

        empGrid.add(new Label("Desired Position:"), 2, 0);
        empGrid.add(desiredPosition, 3, 0);

        empGrid.add(new Label("Desired Salary:"), 0, 1);
        empGrid.add(salaryField, 1, 1);

        empGrid.add(new Label("Authorized to work legally?"), 0, 2);
        empGrid.add(new HBox(10, legalYes, legalNo), 1, 2);

        empGrid.add(new Label("Relatives in company?"), 0, 3);
        empGrid.add(new HBox(10, relYes, relNo), 1, 3);

        empGrid.add(new Label("If yes, explain:"), 0, 4);
        empGrid.add(explainField, 1, 4, 3, 1);

        VBox employmentSection = new VBox(5, employmentLbl, empGrid);


        // ------------------ SUBMIT SECTION ------------------
        Label terms = new Label("By submitting this application, you agree to our policies.");
        terms.setWrapText(true);
        terms.setPadding(new Insets(10));

        submitBtn.setStyle("-fx-font-size: 16px; -fx-padding: 10 20;");

        VBox submitSection = new VBox(10, terms, submitBtn);
        submitSection.setAlignment(Pos.CENTER);
        submitSection.setPadding(new Insets(20));


        // ------------------ MAIN FORM CONTAINER ------------------
        VBox form = new VBox(20, personalSection, employmentSection, submitSection);
        form.setPadding(new Insets(20));
        form.setStyle("-fx-background-color: #f9f9f9; -fx-border-color: black; -fx-border-width: 2;");

        BorderPane root = new BorderPane();
        root.setTop(header);
        root.setCenter(form);

        return root;
    }


    // ------------------ CLEAR FORM AFTER SUBMIT ------------------
    private void clearForm() {
        fullNameField.clear();
        addressField.clear();
        contactField.clear();
        emailField.clear();

        educationBox.getSelectionModel().clearSelection();
        genderGroup.selectToggle(null);

        dateAvailable.setValue(null);

        desiredPosition.clear();
        salaryField.clear();

        legalGroup.selectToggle(null);
        relativesGroup.selectToggle(null);
        explainField.clear();
    }
}
