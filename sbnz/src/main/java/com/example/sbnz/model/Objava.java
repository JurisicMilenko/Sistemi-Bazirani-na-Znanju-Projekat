package com.example.sbnz.model;

import java.io.Serializable;
import java.time.LocalDate;
import java.util.ArrayList;

import javax.persistence.Id;

import org.springframework.data.mongodb.core.mapping.DBRef;
import org.springframework.data.mongodb.core.mapping.Document;

@Document(collection = "objave_db")
public class Objava implements Serializable{
	@Id
	private String id;
	private String tekst;
	private int lajkovi;
	private ArrayList<String> hashtagovi;
	private String prijava;
	private String kreator;
	private LocalDate datum;
	
	public String getId() {
		return id;
	}

	public void setId(String id) {
		this.id = id;
	}
	public Objava(String id, String tekst, int lajkovi, ArrayList<String> hashtagovi, String prijava, String kreator,
			LocalDate datum) {
		super();
		this.id = id;
		this.tekst = tekst;
		this.lajkovi = lajkovi;
		this.hashtagovi = hashtagovi;
		this.prijava = prijava;
		this.kreator = kreator;
		this.datum = datum;
	}

	public String getKreator() {
		return kreator;
	}

	public void setKreator(String kreator) {
		this.kreator = kreator;
	}

	public LocalDate getDatum() {
		return datum;
	}

	public void setDatum(LocalDate datum) {
		this.datum = datum;
	}

	public Objava() {
		super();
	}
	public Objava(String tekst, int lajkovi, ArrayList<String> hashtagovi, String prijava, String kreator,
			LocalDate datum) {
		super();
		this.tekst = tekst;
		this.lajkovi = lajkovi;
		this.hashtagovi = hashtagovi;
		this.prijava = prijava;
		this.kreator = kreator;
		this.datum = datum;
	}

	public Objava(String tekst, int lajkovi, ArrayList<String> hashtagovi, String prijava) {
		super();
		this.tekst = tekst;
		this.lajkovi = lajkovi;
		this.hashtagovi = hashtagovi;
		this.prijava = prijava;
	}

	public String getTekst() {
		return tekst;
	}

	public void setTekst(String tekst) {
		this.tekst = tekst;
	}

	public int getLajkovi() {
		return lajkovi;
	}

	public void setLajkovi(int lajkovi) {
		this.lajkovi = lajkovi;
	}

	public ArrayList<String> getHashtagovi() {
		return hashtagovi;
	}

	public void setHashtagovi(ArrayList<String> hashtagovi) {
		this.hashtagovi = hashtagovi;
	}

	public String getPrijava() {
		return prijava;
	}

	public void setPrijava(String prijava) {
		this.prijava = prijava;
	}

	
}
