package com.example.projetweb;

import java.util.Date;

public class Document {
	private int id;
	private String groupe;
	private int chatId;
	private String nom;
	private Date dateCreation;
	private String contenu;
	
	public Document() {}
	
	public Document(String n, String g) {
		this.nom = n;
		this.groupe = g;
		this.dateCreation = new Date();
	}
	
	public int getId() {
		return id;
	}

	public void setId(int id) {
		this.id = id;
	}
	
	public int getChatId() {
		return chatId;
	}

	public void setChatId(int chatId) {
		this.chatId = chatId;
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

	public void setDateCreation(Date dateCreation) {
		this.dateCreation = dateCreation;
	}

	public String getContenu() {
		return contenu;
	}

	public String getGroupe() {
		return groupe;
	}

	public void setGroupe(String groupe) {
		this.groupe = groupe;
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
