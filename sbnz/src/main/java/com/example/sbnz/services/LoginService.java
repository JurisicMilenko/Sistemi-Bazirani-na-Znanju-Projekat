package com.example.sbnz.services;

import com.example.sbnz.DTOs.profilDTO;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;

import com.example.sbnz.dto.user.RegistracijaDTO;
import com.example.sbnz.dto.user.RegistracijaResponseDTO;

import com.example.sbnz.model.Korisnik;
import com.example.sbnz.model.KorisnikTip;
import com.example.sbnz.model.Profil;

import com.example.sbnz.repository.KorisnikRepository;
import com.example.sbnz.repository.ProfilRepository;

@Service
public class LoginService {
	@Autowired private ProfilRepository profilRep;

	
	public Boolean registracija( Profil profil) {
		Profil pronadjenProfil = profilRep.getOneByMail(profil.getMail());
		BCryptPasswordEncoder bc = new BCryptPasswordEncoder();
		if(pronadjenProfil == null) {
				System.out.println("cane");
				profil.setSifra(bc.encode(profil.getSifra()));
				profil = profilRep.save(profil);
				return true;
		}
		return false;
	}
	
}
