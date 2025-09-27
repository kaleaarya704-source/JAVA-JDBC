package com.jspiders.jdbc;

import java.sql.Connection; 
import java.sql.Driver;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.sql.Statement;

public class JDBCInsert {
	
	private  static Driver driver;
	private static Connection connection;
	private static Statement statement;
	private static String query;
	
	public static void main(String[] args) {
		try {
			openConnection();
			statement = connection.createStatement();
			query = "INSERT INTO users VALUES (4,'Payal','payal@gmail.com',1234567890,'Payal@123')";
			statement.execute(query);
			System.out.println("Record is inserted");
		}catch(ClassNotFoundException |SQLException e ) {
			e.printStackTrace();
			System.out.println("Something went wrong");
		}finally {
			try {
				closeConnection();
				
			} catch (SQLException e) {
				e.printStackTrace();
			}
		}
		
	}
	private static void openConnection() throws SQLException, ClassNotFoundException {
		Class.forName("com.mysql.cj.jdbc.Driver");
		driver = new com.mysql.cj.jdbc.Driver();
		DriverManager.registerDriver(driver);
		connection = DriverManager.getConnection("jdbc:mysql://localhost:3306/demo?user=root&password=root");
	}
	private static void closeConnection() throws SQLException {
		if (statement != null) 
			statement.close();
		if(connection != null)
			connection.close();
		if(driver != null)
			DriverManager.deregisterDriver(driver);
		
	}
}
