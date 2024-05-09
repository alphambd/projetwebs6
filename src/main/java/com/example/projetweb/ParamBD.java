package com.example.projetweb;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.sql.Statement;

import jakarta.servlet.ServletContext;

public class ParamBD {
	protected static String bdUrl;
	protected static String bdLogin;
	protected static String bdPassword;
	
	public static void init(ServletContext context) {
		try {
			Class.forName(context.getInitParameter("JDBC_DRIVER"));
			bdUrl = context.getInitParameter("JDBC_URL");
			bdLogin = context.getInitParameter("JDBC_LOGIN");
			bdPassword = context.getInitParameter("JDBC_PASSWORD");
		} catch (ClassNotFoundException e) {
			e.printStackTrace();
		}
		//testRentreeDonnees();
	}
	/*
	public Connection connecterBDD() throws SQLException {
		Connection connexion = DriverManager.getConnection(bdUrl, bdLogin, bdPassword);
		return connexion;
	}
	
	public void testRentreeDonnees() throws SQLException {
		Connection connexion = connecterBDD();
		String sql = "INSERT INTO User "
				+ "VALUES (NULL, 'Nathan', 'THIERY', 'Nath', 'Yooooo', 'SuperAdmin')"
				+ ";";
		Statement st = connexion.createStatement();
		int i = st.executeUpdate(sql);
		System.out.println(i); // affiche 3 si tout va bien
		st.close();
		connexion.close();
	}*/
}


