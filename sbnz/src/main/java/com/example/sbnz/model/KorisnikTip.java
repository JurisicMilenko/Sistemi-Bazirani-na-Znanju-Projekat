package com.example.sbnz.model;

public enum KorisnikTip {
	AGENCIJA(0),
	KLIJENT(1),
	ADMIN(2)
	;
	
	private final int tip;
	private KorisnikTip(int tip) {
		this.tip=tip;
	}
	public int getTip() {
		return tip;
	}

}
