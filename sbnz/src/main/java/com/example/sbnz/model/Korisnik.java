package com.example.sbnz.model;

import java.io.Serializable;
import java.time.LocalDate;

import javax.persistence.Id;

import org.springframework.data.mongodb.core.mapping.Document;




@Document(collection = "users_db")
public class Korisnik implements Serializable {
	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;

	@Id
	private  String id;

	private String password;

	private String username;
	
	private String email;
	 
    private KorisnikTip tip;
//	private ArrayList<Aranzman> aranzmani;
    private LocalDate datumRegistracije;
    
	public Korisnik(String id, String password, String username, String email, KorisnikTip tip) {
		super();
		this.id = id;
		this.password = password;
		this.username = username;
		this.email = email;
		this.tip = tip;
		
	}

	public Korisnik(String password, String username, String email, KorisnikTip tip) {
		super();
		this.password = password;
		this.username = username;
		this.email = email;
		this.tip = tip;
		this.datumRegistracije= LocalDate.now();
	}

	public Korisnik() {
		super();
		this.datumRegistracije= LocalDate.now();
	}

	public String getId() {
		return id;
	}


	public void setId(String id) {
		this.id = id;
	}

	public String getPassword() {
		return password;
	}

	public void setPassword(String password) {
		this.password = password;
	}

	public String getUsername() {
		return username;
	}

	public void setUsername(String username) {
		this.username = username;
	}

	public String getEmail() {
		return email;
	}

	public void setEmail(String email) {
		this.email = email;
	}

	public KorisnikTip getTip() {
		return tip;
	}

	public void setTip(KorisnikTip tip) {
		this.tip = tip;
	}

	public LocalDate getDatumRegistracije() {
		return datumRegistracije;
	}

	public void setDatumRegistracije(LocalDate datumRegistracije) {
		this.datumRegistracije = datumRegistracije;
	}	
}
