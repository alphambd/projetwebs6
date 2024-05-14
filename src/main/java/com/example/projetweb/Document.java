package com.example.projetweb;

import java.util.Date;

public class Document {
	private int id;
	private int groupeId;
	private String groupe;
	private int chatId;
	private String nom;
	private Date dateCreation;
	private String texte;
	
	public Document() {}
	
	public Document(String n) { 
		this.nom = n;
		this.dateCreation = new Date();
	}
	
	public Document(String n, int gId) { 
		this.nom = n;
		this.groupeId = gId;
		this.dateCreation = new Date();
	}
	
	public Document(int i, String n, String t, int gId, Date d) {
		this.id = i;
		this.nom = n;
		this.texte = t;
		this.groupeId = gId;
		this.dateCreation = d;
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

	public String getTexte() {
		return texte;
	}

	public String getGroupe() {
		return groupe;
	}

	public void setGroupe(String groupe) {
		this.groupe = groupe;
	}

	public void setTexte(String t) {
		this.texte = t;
	}

	public int getGroupeId() {
		return groupeId;
	}

	public void setGroupeId(int groupeId) {
		this.groupeId = groupeId;
	}
}
