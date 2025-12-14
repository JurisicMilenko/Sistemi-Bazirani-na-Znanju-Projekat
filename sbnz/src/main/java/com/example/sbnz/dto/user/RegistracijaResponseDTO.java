package com.example.sbnz.dto.user;

public class RegistracijaResponseDTO {
	private Boolean uspesnaRegistracija;
	private String email;
	public RegistracijaResponseDTO() {
		super();
		// TODO Auto-generated constructor stub
	}
	public Boolean getUspesnaRegistracija() {
		return uspesnaRegistracija;
	}
	public void setUspesnaRegistracija(Boolean uspesnaRegistracija) {
		this.uspesnaRegistracija = uspesnaRegistracija;
	}
	public String getEmail() {
		return email;
	}
	public void setEmail(String email) {
		this.email = email;
	}
	public RegistracijaResponseDTO(Boolean uspesnaRegistracija, String email) {
		super();
		this.uspesnaRegistracija = uspesnaRegistracija;
		this.email = email;
	}
	
	
	
}
