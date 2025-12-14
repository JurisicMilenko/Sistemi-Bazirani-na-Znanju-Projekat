package com.example.sbnz.drools.model;

import com.example.sbnz.model.Objava;

public class ObjavaPopularnost {
	private Objava objava;
	private boolean novo;
	private boolean popularno;
	private boolean lajkovano;
	private boolean tagOverlap;
	
	public ObjavaPopularnost(Objava objava) {
		super();
		this.objava = objava;
		this.novo = false;
		this.popularno = false;
		this.lajkovano = false;
	}
	
	public ObjavaPopularnost(Objava objava, boolean novo, boolean popularno, boolean lajkovano, boolean tagOverlap) {
		super();
		this.objava = objava;
		this.novo = novo;
		this.popularno = popularno;
		this.lajkovano = lajkovano;
		this.tagOverlap = tagOverlap;
	}
	
	public boolean isTagOverlap() {
		return tagOverlap;
	}

	public void setTagOverlap(boolean tagOverlap) {
		this.tagOverlap = tagOverlap;
	}

	public Objava getObjava() {
		return objava;
	}
	public void setObjava(Objava objava) {
		this.objava = objava;
	}
	public boolean isNovo() {
		return novo;
	}
	public void setNovo(boolean novo) {
		this.novo = novo;
	}
	public boolean isPopularno() {
		return popularno;
	}
	public void setPopularno(boolean popularno) {
		this.popularno = popularno;
	}
	public boolean isLajkovano() {
		return lajkovano;
	}
	public void setLajkovano(boolean lajkovano) {
		this.lajkovano = lajkovano;
	}
	
	
}
