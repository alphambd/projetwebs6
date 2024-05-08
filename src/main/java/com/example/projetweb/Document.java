package com.example.projetweb;

import java.sql.Date;

public class Document {
	private int id;
	private int id_groupe;
	private String nom;
	private Date date_creation;
	private String contenu;
	
	public Document(int idg, String n, Date d, String c) {
		this.id_groupe = idg;
		this.nom = n;
		this.date_creation = d;
		this.contenu = c;
	}

	public int getId() {
		return id;
	}

	public void setId(int id) {
		this.id = id;
	}

	public int getId_groupe() {
		return id_groupe;
	}

	public void setId_groupe(int id_groupe) {
		this.id_groupe = id_groupe;
	}

	public String getNom() {
		return nom;
	}

	public void setNom(String nom) {
		this.nom = nom;
	}

	public Date getDateCreation() {
		return date_creation;
	}

	public void setDateCreation(Date date_c) {
		this.date_creation = date_c;
	}

	public String getContenu() {
		return contenu;
	}

	public void setContenu(String contenu) {
		this.contenu = contenu;
	}
	
	// Envoie un message
	public void envoyerMessage() {
		
	}
	
	// Pour recevoir un message
	public void recevoirMessage() {
		
	}
}
