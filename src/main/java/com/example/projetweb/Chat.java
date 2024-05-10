package com.example.projetweb;

import java.util.HashMap;
import java.util.Map;

public class Chat {
	private int id;
	private int id_document;
	private Map<Integer, Message> listeMessages;
	
	public Chat() {
		this.listeMessages = new HashMap<>();
	}
	
	public Chat(int id_doc) {
		this.id_document = id_doc;
		this.listeMessages = new HashMap<>();
	}

	public int getId() {
		return id;
	}

	public void setId(int id) {
		this.id = id;
	}

	public int getIdDocument() {
		return id_document;
	}

	public void setIdDocument(int id_doc) {
		this.id_document = id_doc;
	}

	public Map<Integer, Message> getListeMessages() {
		return listeMessages;
	}

	public void setListeMessages(Map<Integer, Message> listeMessages) {
		this.listeMessages = listeMessages;
	}
}
