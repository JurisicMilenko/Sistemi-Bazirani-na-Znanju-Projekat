package com.example.sbnz.model;

import java.time.LocalDate;

public class Blok {
	private String korisnik1;
	private String korisnik2;
	private LocalDate date;
	public Blok(String korisnik1, String korisnik2, LocalDate date) {
		super();
		this.korisnik1 = korisnik1;
		this.korisnik2 = korisnik2;
		this.date = date;
	}
	public Blok() {
		super();
	}
	public String getKorisnik1() {
		return korisnik1;
	}
	public void setKorisnik1(String korisnik1) {
		this.korisnik1 = korisnik1;
	}
	public String getKorisnik2() {
		return korisnik2;
	}
	public void setKorisnik2(String korisnik) {
		this.korisnik2 = korisnik;
	}
	public LocalDate getDate() {
		return date;
	}
	public void setDate(LocalDate date) {
		this.date = date;
	}
	
}
