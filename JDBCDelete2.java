package com.jspiders.jdbc;

import java.sql.Connection;
import java.sql.Driver;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.SQLException;

public class JDBCDelete2 {
		private static Driver driver;
		private static Connection connection;
		private static PreparedStatement preparedStatement;
		private static String query;
		
		public static void main(String[] args) {
			try {
				openConnection();
				query = "DELETE FROM users WHERE id = 7";
				preparedStatement = connection.prepareStatement(query);
				preparedStatement.execute(query);
				System.out.println("Record is deleted.");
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
