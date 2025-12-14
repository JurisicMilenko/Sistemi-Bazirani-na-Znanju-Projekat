package com.example.sbnz.DTOs;

import java.time.LocalDate;
import java.util.ArrayList;

import com.example.sbnz.model.Objava;
import com.example.sbnz.model.Profil;

public class ObjavaDTO {
	private String tekst;
	private int lajkovi;
	private ArrayList<String> hashtagovi;
	private String kreator;
	private LocalDate datum;
	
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
	
	public ObjavaDTO() {
		super();
	}

	public ObjavaDTO(String tekst, int lajkovi, ArrayList<String> hashtagovi, String kreator, LocalDate datum,
			String prijava) {
		super();
		this.tekst = tekst;
		this.lajkovi = lajkovi;
		this.hashtagovi = hashtagovi;
		this.kreator = kreator;
		this.datum = datum;
		this.prijava = prijava;
	}

	private String prijava;
	
	public ObjavaDTO(String tekst, int lajkovi, ArrayList<String> hashtagovi, String prijava) {
		super();
		this.tekst = tekst;
		this.lajkovi = lajkovi;
		this.hashtagovi = hashtagovi;
		this.prijava = prijava;
	}

	public ObjavaDTO(Objava objava) {
		super();
		this.tekst = objava.getTekst();
		this.lajkovi = objava.getLajkovi();
		this.hashtagovi = objava.getHashtagovi();
		this.prijava = objava.getPrijava();
		this.kreator = objava.getKreator();
		this.datum = objava.getDatum();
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
