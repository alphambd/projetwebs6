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
	private String password;
	private int id;
	private int groupeId;
	private String groupe;
	
	public Utilisateur() { }
	
	public Utilisateur(String ps, String mdp) {
		this.email = ps;
		this.password = mdp;
	}
	
	public Utilisateur(String n, String pn, String e, String pass, int idg) {
		this.nom = n;
		this.prenom = pn;
		this.email = e;
		this.password = pass;
		this.groupeId = idg;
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

	public String getPassword() {
		return password;
	}

	public void setPassword(String password) {
		this.password = password;
	}

	public int getGroupeId() {
		return groupeId;
	}

	public void setGroupeId(int groupeId) {
		this.groupeId = groupeId;
	}

	public String getGroupe() {
		return groupe;
	}

	public void setGroupe(String groupe) {
		this.groupe = groupe;
	}
	
	
	
}
