package application;

import javafx.scene.control.*;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

public class FormValidator {

    // ---------------- VALIDATE FORM ----------------
    public static boolean validateAndSave(FormUI form) {

        // Full Name
        if (!form.fullNameField.getText().matches("[A-Za-z ]{1,50}")) {
            alert("Full Name must contain only letters (max 50 characters).");
            return false;
        }

        // Contact number
        if (!form.contactField.getText().matches("\\d{10}")) {
            alert("Contact Number must be exactly 10 digits.");
            return false;
        }

        // Education
        if (form.educationBox.getValue() == null) {
            alert("Please select your highest educational attainment.");
            return false;
        }

        // Gender
        if (form.genderGroup.getSelectedToggle() == null) {
            alert("Please select your gender.");
            return false;
        }

        // Date Available
        if (form.dateAvailable.getValue() == null) {
            alert("Please choose a valid date.");
            return false;
        }

        // Salary: up to 8 digits + decimals optional
        if (!form.salaryField.getText().matches("\\d{1,8}(\\.\\d{1,2})?")) {
            alert("Salary must be up to 8 digits with optional decimals.\nExamples: 50000 or 75000.50");
            return false;
        }

        saveForm(form); // VALID → Save
        return true;
    }

    // ---------------- SAVE TO DATABASE ----------------
    public static void saveForm(FormUI form) {
        try (Connection con = MyDB.getConnection()) {

            // ❗ 1. Insert into ApplicantTable
            String sql1 = "INSERT INTO ApplicantTable(fullname, address, contact, email, education, gender) VALUES (?,?,?,?,?,?)";

            PreparedStatement ps1 = con.prepareStatement(sql1, PreparedStatement.RETURN_GENERATED_KEYS);
            ps1.setString(1, form.fullNameField.getText());
            ps1.setString(2, form.addressField.getText());
            ps1.setString(3, form.contactField.getText());
            ps1.setString(4, form.emailField.getText());
            ps1.setString(5, form.educationBox.getValue());

            RadioButton selectedGender = (RadioButton) form.genderGroup.getSelectedToggle();
            ps1.setString(6, selectedGender.getText());

            ps1.executeUpdate();

            ResultSet rs = ps1.getGeneratedKeys();
            rs.next();
            int applicantId = rs.getInt(1);


            // ❗ 2. Insert into EmploymentTable
            String sql2 = "INSERT INTO EmploymentTable(applicant_id, date_available, desired_position, salary, legal_authorized, relatives, explanation) VALUES (?,?,?,?,?,?,?)";

            PreparedStatement ps2 = con.prepareStatement(sql2);
            ps2.setInt(1, applicantId);
            ps2.setDate(2, java.sql.Date.valueOf(form.dateAvailable.getValue()));
            ps2.setString(3, form.desiredPosition.getText());
            ps2.setBigDecimal(4, new java.math.BigDecimal(form.salaryField.getText()));

            RadioButton legal = (RadioButton) form.legalGroup.getSelectedToggle();
            ps2.setString(5, legal != null ? legal.getText() : null);

            RadioButton rel = (RadioButton) form.relativesGroup.getSelectedToggle();
            ps2.setString(6, rel != null ? rel.getText() : null);

            ps2.setString(7, form.explainField.getText());

            ps2.executeUpdate();

            alert("Application Submitted Successfully!");

        } catch (Exception e) {
            e.printStackTrace();
            alert("Database Error: " + e.getMessage());
        }
    }

    // ---------------- ALERT HELPER ----------------
    private static void alert(String msg) {
        Alert a = new Alert(Alert.AlertType.INFORMATION);
        a.setHeaderText(null);
        a.setContentText(msg);
        a.show();
    }
}
