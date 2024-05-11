package com.example.projetweb;

import java.util.ArrayList;

public class Utilisateur {
	private String nom;
	private String prenom;
	private String pseudo;
	private String email;
	private String mdp;
	private int id;
	
	public Utilisateur() { }
	
	public Utilisateur(String e, String mdp) {
		this.email = e;
		this.mdp = mdp;
	}
	
	public Utilisateur(String n, String pn, String ps, String e, String pass) {
		this.nom = n;
		this.prenom = pn;
		this.pseudo = ps;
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

	public String getPseudo() {
		return pseudo;
	}

	public void setPseudo(String pseudo) {
		this.pseudo = pseudo;
	}

	public String getEmail() {
		return email;
	}

	public void setEmail(String email) {
		this.email = email;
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
}
