package com.tourplan.db;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class DBConnection {
    private static final String URL = "jdbc:postgresql://localhost:5432/tourplan";
    private static final String USER = "postgres";
    private static final String PASSWORD = "your_password";

    public static Connection getConnection11() throws SQLException {
        return DriverManager.getConnection(URL, USER, PASSWORD);
    }

	public static Connection getConnection1() {
		// TODO Auto-generated method stub
		return null;
	}

	public static Connection getConnection() {
		// TODO Auto-generated method stub
		return null;
	}

	public static Connection getConnection1111() {
		// TODO Auto-generated method stub
		return null;
	}

	
}