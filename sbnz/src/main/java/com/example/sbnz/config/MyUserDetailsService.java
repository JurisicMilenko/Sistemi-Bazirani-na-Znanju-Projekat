package com.example.sbnz.config;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

import com.example.sbnz.model.Korisnik;
import com.example.sbnz.model.Profil;
import com.example.sbnz.repository.KorisnikRepository;
import com.example.sbnz.repository.ProfilRepository;

@Service
public class MyUserDetailsService implements UserDetailsService {

	@Autowired
	private ProfilRepository profilRepository;
	@Override
	public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
		// TODO Auto-generated method stub
//		BCryptPasswordEncoder bc = new BCryptPasswordEncoder();
//		String pw = bc.encode("foo");
//		return new User("foo", pw, new ArrayList<>());
		Profil tempProfil = profilRepository.findByMail(username);
		if(tempProfil == null) {
			throw new UsernameNotFoundException("Nema korisnika sa tim emailom.");
		}
		//na osnovu pronadjenog korisnika kreira se myUserDetails klasa koja implementira
		//interfejs UserDetails(getPassword, getUsername, getAuthorities su kljucne metode) 
		MyUserDetails myUserDetails = new MyUserDetails(tempProfil);
		System.out.println("Korisnik: " + myUserDetails.getUsername());
		return myUserDetails;
	}

}
