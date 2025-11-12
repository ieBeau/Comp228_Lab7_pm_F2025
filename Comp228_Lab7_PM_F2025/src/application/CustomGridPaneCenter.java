package application;

import com.pm.lab7.ApplicationForm;
import com.pm.lab7.SubmitHandlerClass;

import javafx.geometry.HPos;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.control.Button;
import javafx.scene.control.DatePicker;
import javafx.scene.control.Label;
import javafx.scene.control.RadioButton;
import javafx.scene.control.Separator;
import javafx.scene.control.TextField;
import javafx.scene.control.ToggleGroup;
import javafx.scene.layout.ColumnConstraints;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.HBox;
import javafx.scene.layout.Priority;
import javafx.scene.text.Font;
import javafx.scene.text.FontWeight;
import javafx.scene.text.Text;

class CustomGridPaneCenter extends GridPane {

    private TextField txtFullName = new TextField();
    private TextField txtAddress = new TextField();
    private TextField txtContactNumber = new TextField("");
    private TextField txtEmail = new TextField();
    private TextField txtEducation = new TextField();
    private RadioButton rbMale = new RadioButton("Male");
    private RadioButton rbFemale = new RadioButton("Female");
    private RadioButton rbOther = new RadioButton("Other");
    private TextField txtStart = new TextField();
    private DatePicker dpStart = new DatePicker();
    private TextField txtPosition = new TextField();
    private TextField txtSalary = new TextField();
    private RadioButton rbAuthYes = new RadioButton("Yes");
    private RadioButton rbAuthNo = new RadioButton("No");
    private RadioButton rbRelativesYes = new RadioButton("Yes");
    private RadioButton rbRelativesNo = new RadioButton("No");
    private TextField txtRelativesExplanation = new TextField();
    private TextField txtSignature = new TextField();

    public CustomGridPaneCenter() {

        setAlignment(Pos.CENTER);

        setHgap(10);
        setVgap(10);
        setPadding(new Insets(10));

        // Create two columns with equal width
        ColumnConstraints col1 = new ColumnConstraints();
        col1.setPrefWidth(100);
        ColumnConstraints col2 = new ColumnConstraints();
        col2.setPrefWidth(200);
        ColumnConstraints col3 = new ColumnConstraints();
        col3.setPrefWidth(100);
        ColumnConstraints col4 = new ColumnConstraints();
        col4.setPrefWidth(200);

        getColumnConstraints().addAll(col1, col2, col3, col4);

        // Create Personal Information Section
        Text section1 = new Text("Personal Information");
        section1.setFont(Font.font("Arial", FontWeight.BOLD, 18));
        add(section1, 0, 0, 2, 1);
        GridPane.setColumnSpan(section1, 2);
        GridPane.setHalignment(section1, HPos.LEFT);

        // Get Full Name
        Label lblFullName = new Label("Full Name");
        add(lblFullName, 0, 1);
        add(txtFullName, 1, 1, 3, 1);

        // Get Address
        Label lblAddress = new Label("Current Address");
        add(lblAddress, 0, 2);
        add(txtAddress, 1, 2, 3, 1);

        // Get Contact Number
        Label lblContactNumber = new Label("Contact Number");
        lblContactNumber.setWrapText(true);
        add(lblContactNumber, 0, 3);
        add(txtContactNumber, 1, 3);

        // Get Email Address
        Label lblEmail = new Label("Email Address");
        lblEmail.setWrapText(true);
        add(lblEmail, 2, 3);
        add(txtEmail, 3, 3);

        // Get Highest Education Level
        Label lblEducation = new Label("Highest Education Attainment");
        lblEducation.setWrapText(true);
        add(lblEducation, 0, 4);
        add(txtEducation, 1, 4);

        // Get Gender
        Label lblGender = new Label("Gender");
        add(lblGender, 2, 4);
        ToggleGroup tgGender = new ToggleGroup();
        rbMale.setToggleGroup(tgGender);
        rbFemale.setToggleGroup(tgGender);
        rbOther.setToggleGroup(tgGender);
        
        HBox hbGender = new HBox(10, rbMale, rbFemale, rbOther);
        hbGender.setAlignment(Pos.CENTER_LEFT); // vertically center children, keep them left-aligned horizontally
        GridPane.setValignment(hbGender, javafx.geometry.VPos.CENTER);
        add(hbGender, 3, 4);

        // Create Employment Eligibility Section
        Text section2 = new Text("Employment Eligibility");
        section2.setFont(Font.font("Arial", FontWeight.BOLD, 18));
        add(section2, 0, 6, 2, 1);
        GridPane.setColumnSpan(section2, 2);
        GridPane.setHalignment(section2, HPos.LEFT);

        // Get Date Available
        Label lblStart = new Label("Date Available");
        lblStart.setWrapText(true);
        add(lblStart, 0, 7);
        
        dpStart.setPromptText("yyyy/mm/dd");
        dpStart.setOnAction(e -> {
            if (dpStart.getValue() != null) txtStart.setText(dpStart.getValue().toString());
        });
        add(dpStart, 1, 7, 3, 1);

        // Get Desired Position
        Label lblPosition = new Label("Desired Position");
        lblPosition.setWrapText(true);
        add(lblPosition, 2, 7);
        add(txtPosition, 3, 7);

        // Get Desired Salary
        Label lblSalary = new Label("Desired Salary");
        add(lblSalary, 0, 8);
        add(txtSalary, 1, 8, 3, 1);

        // Get Employment Authorization Status
        Label lblAuthorization = new Label("Are you legally authorized to work in the country?");
        add(lblAuthorization, 0, 9, 4, 1);
        ToggleGroup tgAuthorization = new ToggleGroup();
        rbAuthYes.setToggleGroup(tgAuthorization);
        rbAuthNo.setToggleGroup(tgAuthorization);

        HBox hbAuthorization = new HBox(10, rbAuthYes, rbAuthNo);
        add(hbAuthorization, 0, 10, 4, 1);
        
        // Get Relatives in Company
        Label lblRelatives = new Label("Do you have any relatives working for our company?");
        add(lblRelatives, 0, 11, 4, 1);
        ToggleGroup tgRelatives = new ToggleGroup();
        rbRelativesYes.setToggleGroup(tgRelatives);
        rbRelativesNo.setToggleGroup(tgRelatives);

        HBox hbRelatives = new HBox(10, rbRelativesYes, rbRelativesNo);
        add(hbRelatives, 0, 12, 4, 1);

        Label lblRelativesYes = new Label("If yes, please explain further");
        lblRelativesYes.setWrapText(true);
        add(lblRelativesYes, 0, 13);
        add(txtRelativesExplanation, 1, 13, 3, 1);

        // Horizontal separator spanning full width of the window
        Separator sep1 = new Separator();
        sep1.setPrefWidth(Double.MAX_VALUE);
        sep1.setMaxWidth(Double.MAX_VALUE);
        GridPane.setHgrow(sep1, Priority.ALWAYS);
        GridPane.setMargin(sep1, new Insets(5, 0, 5, 0));
        GridPane.setHalignment(sep1, HPos.CENTER);
        add(sep1, 0, 14, 4, 1);

        // Legal Agreement and Signature
        Label lblLegal = new Label("By submitting this application, you agree to adhere to company policies and provide accurate information throughout the employment process.");
        lblLegal.setWrapText(true);
        add(lblLegal, 0, 15, 2, 1);
        
        Label lblSignature = new Label("Applicant's Signature");
        lblSignature.setWrapText(true);
        
        GridPane.setHalignment(lblSignature, HPos.RIGHT);
        add(lblSignature, 2, 15);

        txtSignature.setPrefHeight(50);
        HBox.setHgrow(txtSignature, Priority.ALWAYS);
        add(txtSignature, 3, 15);

        // Horizontal separator spanning full width of the window
        Separator sep2 = new Separator();
        sep1.setPrefWidth(Double.MAX_VALUE);
        sep1.setMaxWidth(Double.MAX_VALUE);
        GridPane.setHgrow(sep1, Priority.ALWAYS);
        GridPane.setMargin(sep1, new Insets(5, 0, 5, 0));
        GridPane.setHalignment(sep1, HPos.CENTER);
        add(sep2, 0, 16, 4, 1);

        // Create Submit Button
        Button bySubmit = new Button("Send Application");
        bySubmit.setStyle((bySubmit.getStyle() == null ? "" : bySubmit.getStyle())
            + "-fx-background-color: green; -fx-text-fill: white; -fx-cursor: hand;");
        add(bySubmit, 0, 17, 4, 1);
        GridPane.setHalignment(bySubmit, HPos.CENTER);

        // Set Submit Button Actions
        bySubmit.setOnAction(e -> {
            ApplicationForm applicationForm = CreateApplicationForm();
            if (applicationForm == null) return;

            SubmitHandlerClass hdlSubmit = new SubmitHandlerClass(applicationForm);
            hdlSubmit.handle(e);
        });

        // Create Clear Button
        Button byClear = new Button("Clear");
        add(byClear, 3, 17);
        byClear.setStyle((byClear.getStyle() == null ? "" : byClear.getStyle())
            + "-fx-cursor: hand;");
        GridPane.setHalignment(byClear, HPos.RIGHT);
        byClear.setOnAction(e -> ClearFormFields());
        
    }

    private void ClearFormFields() {
        txtFullName.clear();
        txtAddress.clear();
        txtContactNumber.clear();
        txtEmail.clear();
        txtEducation.clear();
        rbMale.setSelected(false);
        rbFemale.setSelected(false);
        rbOther.setSelected(false);
        txtStart.clear();
        dpStart.setValue(null);
        txtPosition.clear();
        txtSalary.clear();
        rbAuthYes.setSelected(false);
        rbAuthNo.setSelected(false);
        rbRelativesYes.setSelected(false);
        rbRelativesNo.setSelected(false);
        txtRelativesExplanation.clear();
        txtSignature.clear();
        txtFullName.requestFocus();
    }

    private ApplicationForm CreateApplicationForm() {
        // Determine selected gender radio button
        String genderAnswer = rbMale.isSelected() ? "Male"
            : rbFemale.isSelected() ? "Female"
            : rbOther.isSelected() ? "Other"
            : "";

        // Determine selected authorization radio button
        String authorizationAnswer = rbAuthYes.isSelected() ? "Yes"
            : rbAuthNo.isSelected() ? "No"
            : "";

        // Determine selected relatives radio button
        String relativesAnswer = rbRelativesYes.isSelected() ? "Yes"
            : rbRelativesNo.isSelected() ? "No"
            : "";

        // Create the object with values from the form
        ApplicationForm application = new ApplicationForm();
        application.setFullName(txtFullName.getText().trim());
        application.setAddress(txtAddress.getText().trim());
        application.setContactNumber(txtContactNumber.getText().trim());
        application.setEmail(txtEmail.getText().trim());
        application.setEducation(txtEducation.getText().trim());
        application.setGender(genderAnswer);
        application.setStartDate(txtStart.getText().trim());
        application.setPosition(txtPosition.getText().trim());
        application.setSalary(txtSalary.getText().trim());
        application.setAuthorization(authorizationAnswer);
        application.setRelativesInCompany(relativesAnswer);
        application.setRelativesExplanation(txtRelativesExplanation.getText().trim());
        application.setSignature(txtSignature.getText().trim());

        return application;
    }

}
