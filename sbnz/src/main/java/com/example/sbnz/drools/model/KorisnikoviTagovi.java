package com.example.sbnz.drools.model;

import java.util.ArrayList;

public class KorisnikoviTagovi {
	private ArrayList<String> tagovi;

	
	
	public KorisnikoviTagovi(ArrayList<String> tagovi) {
		super();
		this.tagovi = tagovi;
	}
	public KorisnikoviTagovi() {
		super();
		this.tagovi = new ArrayList<String>();
	}
	public ArrayList<String> getTagovi() {
		return tagovi;
	}

	public void setTagovi(ArrayList<String> tagovi) {
		this.tagovi = tagovi;
	}
	public void addTag(String tag) {
		this.tagovi.add(tag);
	}
	
}
