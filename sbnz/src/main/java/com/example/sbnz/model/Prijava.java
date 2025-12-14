package com.example.sbnz.model;

import java.time.LocalDate;

public class Prijava {
	private Objava objava;
	private String kreatorObjava;
	private LocalDate date;

	

	public Prijava(Objava objava, String kreatorObjava, LocalDate date) {
		super();
		this.objava = objava;
		this.kreatorObjava = kreatorObjava;
		this.date = date;
	}

	public String getKreatorObjava() {
		return kreatorObjava;
	}

	public void setKreatorObjava(String kreatorObjava) {
		this.kreatorObjava = kreatorObjava;
	}

	public LocalDate getDate() {
		return date;
	}

	public void setDate(LocalDate date) {
		this.date = date;
	}

	public Objava getObjava() {
		return objava;
	}

	public void setObjava(Objava objava) {
		this.objava = objava;
	}

	public Prijava() {
		super();
	}
	
}
