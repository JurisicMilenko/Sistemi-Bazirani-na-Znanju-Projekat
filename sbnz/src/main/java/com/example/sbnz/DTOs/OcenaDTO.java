package com.example.sbnz.DTOs;

public class OcenaDTO {
	private String objava;
	private String kreator;
	
	public OcenaDTO(String ocena, String hashtag) {
		super();
		this.objava = ocena;
		this.kreator = hashtag;
	}

	public String getOcena() {
		return objava;
	}

	public void setOcena(String ocena) {
		this.objava = ocena;
	}


	public String getHashtag() {
		return kreator;
	}
	
	public String getObjava() {
		return objava;
	}

	public void setObjava(String objava) {
		this.objava = objava;
	}

	public String getKreator() {
		return kreator;
	}

	public void setKreator(String kreator) {
		this.kreator = kreator;
	}

	public void setHashtag(String hashtag) {
		this.kreator = hashtag;
	}
}
