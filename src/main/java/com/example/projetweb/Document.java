package com.example.projetweb;

import java.util.Date;

public class Document {
	private int id;
	private int idGroupe;
	private String nom;
	private Date dateCreation;
	private String contenu;
	
	public Document() {}
	
	public Document(int idg, String n, String c) {
		this.idGroupe = idg;
		this.nom = n;
		this.dateCreation = new Date();
		this.contenu = c;
	}

	public int getId() {
		return id;
	}

	public void setId(int id) {
		this.id = id;
	}

	public int getIdGroupe() {
		return idGroupe;
	}

	public void setIdGroupe(int id_groupe) {
		this.idGroupe = id_groupe;
	}

	public String getNom() {
		return nom;
	}

	public void setNom(String nom) {
		this.nom = nom;
	}

	public Date getDateCreation() {
		return dateCreation;
	}

	public void setDateCreation(Date date_c) {
		this.dateCreation = date_c;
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
	
	public static void ajouterDocument(Document d) {
		
	}
}
