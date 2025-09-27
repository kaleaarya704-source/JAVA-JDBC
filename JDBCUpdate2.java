package com.jspiders.jdbc;

import java.sql.Connection;
import java.sql.Driver;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.SQLException;

public class JDBCUpdate2 {
		private static Driver driver;
		private static Connection connection;
		private static PreparedStatement preparedStatement;
		private static String query;
		
		public static void main(String[] args) {
			try {
				openConnection();
				query = "UPDATE users SET password = 'Pradnya@5678' WHERE id = 6";
				preparedStatement = connection.prepareStatement(query);
				preparedStatement.execute(query);
				System.out.println("Record is updated.");
			} catch (ClassNotFoundException | SQLException e) {
				e.printStackTrace();
			}finally {
				try {
					closeConnection();
				} catch (SQLException e) {
					e.printStackTrace();
				}
			}
		}
		
		private static void openConnection() throws ClassNotFoundException, SQLException {
			Class.forName("com.mysql.cj.jdbc.Driver");
			driver = new com.mysql.cj.jdbc.Driver();
			DriverManager.registerDriver(driver);
			connection = DriverManager.getConnection("jdbc:mysql://localhost:3306/demo", "root", "root");
		}
		private static void closeConnection() throws SQLException {
			if(connection != null)
				connection.close();
			if(preparedStatement != null)
				preparedStatement.close();
			if(driver != null)
				DriverManager.deregisterDriver(driver);
		}
}
