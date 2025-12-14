package com.example.sbnz.model;

import java.io.Serializable;
import java.util.ArrayList;

import org.springframework.data.mongodb.core.mapping.DBRef;
import org.springframework.data.mongodb.core.mapping.Document;

@Document(collection = "mesta_db")
public class Mesto implements Serializable{
	private String naziv;
	private String drzava;
	private String grad;
	@DBRef
	private ArrayList<Ocena> ocene;
	private String opis;
	private String hashtag;
	
	public Mesto(String naziv, String drzava, String grad, ArrayList<Ocena> ocene, String opis, String hashtag) {
		super();
		this.naziv = naziv;
		this.drzava = drzava;
		this.grad = grad;
		this.ocene = ocene;
		this.opis = opis;
		this.hashtag = hashtag;
	}

	public String getNaziv() {
		return naziv;
	}

	public void setNaziv(String naziv) {
		this.naziv = naziv;
	}

	public String getDrzava() {
		return drzava;
	}

	public void setDrzava(String drzava) {
		this.drzava = drzava;
	}

	public String getGrad() {
		return grad;
	}

	public void setGrad(String grad) {
		this.grad = grad;
	}

	public ArrayList<Ocena> getOcene() {
		return ocene;
	}

	public void setOcene(ArrayList<Ocena> ocene) {
		this.ocene = ocene;
	}

	public String getOpis() {
		return opis;
	}

	public void setOpis(String opis) {
		this.opis = opis;
	}

	public String getHashtag() {
		return hashtag;
	}

	public void setHashtag(String hashtag) {
		this.hashtag = hashtag;
	}
	
	
}
