package com.example.sbnz.drools.model;

import java.util.ArrayList;
import java.util.Collection;

import com.example.sbnz.model.Objava;

public class PreporuceneObjave {
	private Collection<Objava> preporuke;

	public PreporuceneObjave(Collection<Objava> preporuke) {
		super();
		this.preporuke = preporuke;
	}
	public PreporuceneObjave() {
		super();
		this.preporuke = new ArrayList<Objava>();
	}
	public Collection<Objava> getPreporuke() {
		return preporuke;
	}
	public void setPreporuke(Collection<Objava> preporuke) {
		this.preporuke = preporuke;
	}
	public void preporuci(Objava objava) {
		this.preporuke.add(objava);
	}
	
}
