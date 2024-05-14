package com.example.projetweb;

public class Groupe {
	private int id;
	private String nom;
	
	public Groupe() {}

	public Groupe(int id, String n) {
		this.id = id;
		this.nom = n;
	}
	public int getId() {
		return id;
	}

	public void setId(int id) {
		this.id = id;
	}

	public String getNom() {
		return nom;
	}

	public void setNom(String nom) {
		this.nom = nom;
	}
	
}
