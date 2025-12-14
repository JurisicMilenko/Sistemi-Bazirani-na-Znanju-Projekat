package com.example.sbnz.model;

import java.io.Serializable;

import org.springframework.data.mongodb.core.mapping.Document;

@Document(collection = "ocene_db")
public class Ocena implements Serializable{
	private int ocena;
	private String kreator;
	private String objava;
	
	public Ocena( String kreator, String objava) {
		super();
		this.kreator = kreator;
		this.objava = objava;
	}

	public Ocena() {
		super();
	}

	public String getKreator() {
		return kreator;
	}

	public void setKreator(String kreator) {
		this.kreator = kreator;
	}

	public String getObjava() {
		return objava;
	}

	public void setObjava(String objava) {
		this.objava = objava;
	}

	public String getHashtag() {
		return kreator;
	}

	public void setHashtag(String hashtag) {
		this.kreator = hashtag;
	}
	
	
}
