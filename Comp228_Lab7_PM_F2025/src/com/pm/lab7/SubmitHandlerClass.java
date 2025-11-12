package com.pm.lab7;

import java.sql.*;

import javafx.event.ActionEvent;
import javafx.event.EventHandler;
import javafx.scene.control.Alert.AlertType;

public class SubmitHandlerClass implements EventHandler<ActionEvent>{

	private ApplicationForm application;

	public SubmitHandlerClass(ApplicationForm application) {
		this.application = application;
	}

	@Override
	public void handle(ActionEvent arg0) {
		ResultSet resultSet = null;

		try (
			Connection conn = DbConnection.getConnection();
		) {

			String query = "INSERT INTO week10_LabWork_PierreMoreau "
				+ "(full_name, address, contact_number, email, education, gender, start_date, position, salary, authorization, relatives_in_company, relatives_explanation, signature) "
				+ "VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?)";
				
			try (PreparedStatement ps = conn.prepareStatement(query, Statement.RETURN_GENERATED_KEYS)) {
				ps.setString(1, application.getFullName());
				ps.setString(2, application.getAddress());
				ps.setString(3, application.getContactNumber());
				ps.setString(4, application.getEmail());
				ps.setString(5, application.getEducation());
				ps.setString(6, application.getGender());
				ps.setString(7, application.getStartDate());
				ps.setString(8, application.getPosition());
				ps.setInt(9, application.getSalary().isBlank() ? 0 : Integer.parseInt(application.getSalary()));
				ps.setString(10, application.getAuthorization());
				ps.setString(11, application.getRelativesInCompany());
				ps.setString(12, application.getRelativesExplanation());
				ps.setString(13, application.getSignature());
				ps.executeUpdate();

				resultSet = ps.getGeneratedKeys();
				if (resultSet.next()) {
					int generatedId = resultSet.getInt(1);

					if (generatedId > 0) {
						Alerts alert = new Alerts();
						alert.alert("Application Submitted", "Your application has been successfully submitted! Your application ID is: " + generatedId, AlertType.INFORMATION);
					} else {
						Alerts alert = new Alerts();
						alert.alert("Submission Failed", "There was an error submitting your application. Please try again.", AlertType.ERROR);
					}
				}
			}
			
			System.out.println("Application Sent");
			
		} catch (SQLException e) {
			e.printStackTrace();
			Alerts alert = new Alerts();
			alert.alert("Submission Failed", "There was an error submitting your application. Please try again.", AlertType.ERROR);		
		}

	}

}
