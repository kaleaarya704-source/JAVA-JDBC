package com.jspiders.jdbc;

import java.sql.Connection; 
import java.sql.DriverManager;
import java.sql.SQLException;
import java.sql.Statement;

import com.mysql.cj.jdbc.Driver;

public class CreateDatabase {
	public static void main(String[] args) throws ClassNotFoundException, SQLException {
		
		//Load the driver
		Class.forName("com.mysql.cj.jdbc.Driver");
		
		//Register the driver
		Driver driver = new  Driver();
		DriverManager.registerDriver(driver);
		
		//Establish the connection
		Connection connection = DriverManager.getConnection("jdbc:mysql://localhost:3306?user=root&password=root");
		
		//Create the statement
		Statement statement = connection.createStatement();
		
		//Execute statement
		statement.execute("CREATE DATABASE demo");
		
		//Process result
		System.out.println("Database created");
		
		//Close connection
		statement.close();
		connection.close();
		
		//De-register the driver
		DriverManager.deregisterDriver(driver);
		
	}
}
