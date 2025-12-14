package com.example.sbnz.dto.user;

import java.time.LocalDateTime;

public class RegistracijaDTO {
	
	private String password;
	private String username;
	private String email;
    private String tip;
    //samo za klijenta
    private String ime;
    private String prezime;
    
    //datum
	public RegistracijaDTO() {
		super();
		// TODO Auto-generated constructor stub
	}
	public RegistracijaDTO(String password, String username, String email, String tip) {
		super();
		this.password = password;
		this.username = username;
		this.email = email;
		this.tip = tip;
		this.ime="";
		this.prezime="";
	}
	public RegistracijaDTO(String password, String username, String email, String tip, String ime, String prezime) {
		super();
		this.password = password;
		this.username = username;
		this.email = email;
		this.tip = tip;
		this.ime = ime;
		this.prezime = prezime;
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
	public String getTip() {
		return tip;
	}
	public void setTip(String tip) {
		this.tip = tip;
	}
	public String getIme() {
		return ime;
	}
	public void setIme(String ime) {
		this.ime = ime;
	}
	public String getPrezime() {
		return prezime;
	}
	public void setPrezime(String prezime) {
		this.prezime = prezime;
	}

}
