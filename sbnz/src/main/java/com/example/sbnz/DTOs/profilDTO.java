package com.example.sbnz.DTOs;

import org.springframework.data.mongodb.core.mapping.DBRef;

import com.example.sbnz.model.Mesto;
import com.example.sbnz.model.Profil;

import jakarta.persistence.Id;


public class profilDTO {
	private String id;
	private String ime;
	private String prezime;
	private String mail;
	private String sifra;
	private String lokacija;
	
	public profilDTO(String id, String ime, String prezime, String mail, String sifra, String lokacija) {
		super();
		this.id = id;
		this.ime = ime;
		this.prezime = prezime;
		this.mail = mail;
		this.sifra = sifra;
		this.lokacija = lokacija;
	}
	public profilDTO(Profil profil) {
		super();
		this.id = profil.getId();
		this.ime = profil.getIme();
		this.prezime = profil.getPrezime();
		this.mail = profil.getMail();
		this.sifra = profil.getSifra();
		this.lokacija = profil.getLokacija();
	}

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
