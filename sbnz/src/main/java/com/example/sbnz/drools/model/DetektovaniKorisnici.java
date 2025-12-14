package com.example.sbnz.drools.model;

import java.util.ArrayList;
import java.util.Collection;

import com.example.sbnz.model.Objava;
import com.example.sbnz.model.Profil;

public class DetektovaniKorisnici {
	private Collection<Profil> korisnici;

	public DetektovaniKorisnici(Collection<Profil> preporuke) {
		super();
		this.korisnici = preporuke;
	}
	public DetektovaniKorisnici() {
		super();
		this.korisnici = new ArrayList<Profil>();
	}
	public Collection<Profil> getKorisnici() {
		return korisnici;
	}
	public void setKorisnici(Collection<Profil> preporuke) {
		this.korisnici = preporuke;
	}
	public void preporuci(Profil objava) {
		this.korisnici.add(objava);
	}
}
