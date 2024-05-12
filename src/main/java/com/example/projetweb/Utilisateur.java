package com.example.projetweb;

import java.io.FileNotFoundException;
import java.io.IOException;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class Utilisateur {
	private String nom;
	private String prenom;
	private String email;
	private String role;
	private String mdp;
	private int id;
	
	public Utilisateur() { }
	
	public Utilisateur(String ps, String mdp) {
		this.email = ps;
		this.mdp = mdp;
	}
	
	public Utilisateur(String n, String pn, String e, String pass) {
		this.nom = n;
		this.prenom = pn;
		this.email = e;
		this.mdp = pass;
	}
	
	public String getNom() {
		return nom;
	}

	public void setNom(String nom) {
		this.nom = nom;
	}

	public String getPrenom() {
		return prenom;
	}

	public void setPrenom(String prenom) {
		this.prenom = prenom;
	}

	public String getEmail() {
		return email;
	}

	public void setEmail(String e) {
		this.email = e;
	}

	public String getRole() {
		return role;
	}

	public void setRole(String r) {
		this.role = r;
	}

	public int getId() {
		return id;
	}

	public void setId(int id) {
		this.id = id;
	}
	
	// Vérifie si les infos du user sont valides, si oui l'ajoute dans la BD
	public static boolean isValid(String n, String pn, String ps, String e, String pass){
		if(n.length() >= 2 && pn.length() >= 2 && ps.length() >= 2 && e.length() >= 10 && pass.length() >= 2) {
			return true;
		}
		
		return false;
	}
	
	// vérifie si le user existe dans BD
	public static boolean authentifier(String e, String pass){
		if(e.length() >= 2 && pass.length() >= 2) {
			return true;
		}
		
		return false;
	}
	/*
	public static int authentifier(String p, String mdp) throws IOException, FileNotFoundException{
		int idu = -1;
		try {
			Connection c = DriverManager.getConnection(bdUrl, bdLogin, bdPassword);
			String sql = "SELECT ID, Pseudo "
					+ "FROM user "
					+ "WHERE pseudo = ? "
					+ "AND mdp = ?;";
			
			PreparedStatement pst = c.prepareStatement(sql);
			pst.setString(1, p);
			pst.setString(2, mdp);
			
			ResultSet rs = pst.executeQuery();
			if(rs.next()) {
				idu = rs.getInt("id");
			}	
			rs.close();
			pst.close();
			c.close();
		} catch (SQLException e) {
			e.printStackTrace();
		}	
		if(idu == -1) {
			System.out.println("Aucun utilisateur correspondant.");
		}
		else {
			System.out.println("Utilisateur trouvé.");
		}
		return idu;
	}*/
}
