package com.example.sbnz.model;

import java.io.Serializable;

import javax.persistence.Id;

import org.springframework.data.mongodb.core.mapping.DBRef;
import org.springframework.data.mongodb.core.mapping.Document;

@Document(collection = "users_db")
public class Profil implements Serializable{
	@Id
	private String id;
	private String ime;
	private String prezime;
	private String mail;
	private String sifra;
	private String lokacija;
	
	public Profil(String id, String ime, String prezime, String mail, String sifra, String lokacija) {
		super();
		this.id = id;
		this.ime = ime;
		this.prezime = prezime;
		this.mail = mail;
		this.sifra = sifra;
		this.lokacija = lokacija;
	}
	public Profil(String sifra, String ime, String prezime, String mail, String lokacija) {
		super();
		this.ime = ime;
		this.prezime = prezime;
		this.mail = mail;
		this.sifra = sifra;
		this.lokacija = lokacija;
	}
	public Profil() {}

	public String getId() {
		return id;
	}

	public void setId(String id) {
		this.id = id;
	}

	public String getIme() {
		return ime;
	}

	public void setIme(String ime) {
		this.ime = ime;
	}

	public String getPrezime() {
		return prezime;
	}

	public void setPrezime(String prezime) {
		this.prezime = prezime;
	}

	public String getMail() {
		return mail;
	}

	public void setMail(String mail) {
		this.mail = mail;
	}

	public String getSifra() {
		return sifra;
	}

	public void setSifra(String sifra) {
		this.sifra = sifra;
	}

	public String getLokacija() {
		return lokacija;
	}

	public void setLokacija(String lokacija) {
		this.lokacija = lokacija;
	}
	
	
}
