package com.example.sbnz.DTOs;

public class PrijateljiDTO {
	private String korisnik1;
	private String korisnik2;
	public PrijateljiDTO(String korisnik1, String korisnik2) {
		super();
		this.korisnik1 = korisnik1;
		this.korisnik2 = korisnik2;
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
	public void setKorisnik2(String korisnik2) {
		this.korisnik2 = korisnik2;
	}
}
