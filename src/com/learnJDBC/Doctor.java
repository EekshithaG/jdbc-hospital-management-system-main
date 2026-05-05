package com.learnJDBC;
import java.sql.*;
import java.util.*;
//Class to manage Doctor-related operations in the database
public class Doctor {
	private Connection connection;// JDBC connection to the database
	public Doctor(Connection connection) {// Constructor: Initializes the Doctor object with a database connection
		this.connection=connection;
	}
	public void viewDoctors() // Method to view all doctors stored in the database
	{
		String query = "select * from doctors";//SQL Query to retrieve all doctors
		try {
			PreparedStatement preparedStatement = connection.prepareStatement(query);// Prepare SQL statement to avoid SQL injection
			ResultSet resultset = preparedStatement.executeQuery();// Execute the query and store the result in ResultSet
			 // Print table headers
			System.out.println("Doctors: ");
			System.out.println("+--------------+----------------------+-------------------+");
			System.out.println("| Doctors ID   |  Name                | Specilization      |");
			System.out.println("+--------------+----------------------+-------------------+");
			// Loop through each doctor record in the ResultSet
			while(resultset.next())
			{
				int id = resultset.getInt("id");// Get doctor's ID
				String name = resultset.getString("name");// Get doctor's name
				String  Specilization = resultset.getString("Specilization");// Get doctor's Specilization
				System.out.printf("|%-13s|%-21s|%-10s|\n", id, name, Specilization);// Print doctor details in table format with fixed column widths
				System.out.println("+--------------+----------------------+-------------------+"); // Print row separator
			}
		}catch(SQLException e)
			{
			 // Handle any SQL exceptions (errors in database operations)
			    e.printStackTrace();
			}
			
			
		}
	// Method to check if a doctor exists in the database by their ID
	public boolean getDoctorByID(int id)
	{
		String query = "select * from doctors where ID =?";// SQL query with placeholder for ID
		try {
			PreparedStatement preparedStatement = connection.prepareStatement(query);// Prepare statement to avoid SQL injection
			preparedStatement.setInt(1, id);// Set the value for the ID placeholder
			ResultSet resultset = preparedStatement.executeQuery();// Execute the query
			if(resultset.next())// If the ResultSet has data, the doctor exists
			{
				return true;
			}
			else {
				return false; // Doctor not found
			}
		}catch(SQLException e) {e.printStackTrace();}// Handle SQL exception
		return false;// Default return if exception occurs or doctor not found
	}

}
