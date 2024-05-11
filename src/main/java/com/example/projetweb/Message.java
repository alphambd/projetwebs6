package com.example.projetweb;

public class Message {
	private int id;
	private int id_user;
	private String contenu;
	
	public Message() {}
	
	public Message(int idu, String c) {
		this.id_user = idu;
		this.contenu = c;
	}

	public int getId() {
		return id;
	}

	public void setId(int id) {
		this.id = id;
	}

	public int getIdUser() {
		return id_user;
	}

	public void setIdUser(int idu) {
		this.id_user = idu;
	}

	public String getContenu() {
		return contenu;
	}

	public void setContenu(String contenu) {
		this.contenu = contenu;
	}
}
