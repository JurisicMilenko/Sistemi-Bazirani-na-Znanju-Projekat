package com.example.sbnz.controller;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.stream.Collectors;

import com.example.sbnz.repository.OcenaRepository;
import com.example.sbnz.services.LoginService;
import com.example.sbnz.services.OcenaService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Component;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestHeader;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.sbnz.DTOs.profilDTO;
import com.example.sbnz.config.GenerateJwt;
import com.example.sbnz.config.MyUserDetailsService;
import com.example.sbnz.config.auth.AuthService;
import com.example.sbnz.dto.user.LoginDTO;
import com.example.sbnz.dto.user.LoginResponseDTO;
import com.example.sbnz.dto.user.RegistracijaDTO;
import com.example.sbnz.dto.user.RegistracijaResponseDTO;
import com.example.sbnz.model.Profil;
import com.example.sbnz.repository.KorisnikRepository;
import com.example.sbnz.repository.ProfilRepository;


@RestController
@RequestMapping("/")
public class LoginController {
	@Autowired private KorisnikRepository kRep;
	@Autowired private ProfilRepository profilRep;
	//@Autowired private InitializeDbService initServ;
	@Autowired private LoginService loginServ;
	@Autowired private OcenaRepository oRep;
	
	@Autowired private AuthenticationManager authenticationManager;
	@Autowired private MyUserDetailsService myUserDetailsService;
	@Autowired private GenerateJwt generateJwt;
	
	
	
	
	
	@GetMapping("/initialize")
	public ResponseEntity<Boolean> initalize(){
		Boolean dodat=false;				
		//dodat=initServ.initialize();
		return new ResponseEntity<Boolean>(dodat, HttpStatus.OK);

	}
	
	@PostMapping("/authenticate")
	public ResponseEntity<LoginResponseDTO> authenticateUser(@RequestBody LoginDTO dto) throws Exception{
		try {
			System.out.println("Logging in..."+" "+dto.getEmail()+", "+dto.getPassword());
			//BCryptPasswordEncoder bc = new BCryptPasswordEncoder();
			authenticationManager.authenticate(new UsernamePasswordAuthenticationToken(dto.getEmail(),dto.getPassword() ));
			
		}catch(Exception e) {
			e.printStackTrace();
			ResponseEntity<LoginResponseDTO> resp= new ResponseEntity<LoginResponseDTO>(HttpStatus.NO_CONTENT);
			return resp;
		}
		//AKO USPESNO PRODJE AUTENTIFIKACIJU TREBA IZGENERISATI TOKEN KOJI CE DALJE
		//SLATI UZ SVAKI ZAHTEV
		final UserDetails userDetails = myUserDetailsService.loadUserByUsername(dto.getEmail());
		final String jwt = generateJwt.generateToken(userDetails);
		System.out.println("TOKEN KOJI SE SALJE U ODGOVORU NA ZAHTEV ZA LOGIN: " + jwt);
		
		ResponseEntity<LoginResponseDTO> resp = ResponseEntity.ok(new LoginResponseDTO(jwt));
		return resp;//ResponseEntity.ok(new LoginResponseDTO(jwt));
	}
	
	//@PreAuthorize("hasAnyAuthority('KLIJENT')")
	@GetMapping("/getUser")
	public ResponseEntity<profilDTO> getCurrentUser(@RequestHeader("Authorization") String AuthorizationHeader){
		String token= AuthorizationHeader.substring(7);
		String email= generateJwt.extractEmail(token);
		System.out.println("ZAHTEVAN PROFIL KORISNIKA : "+email);
		Profil profil = profilRep.findByMail(email);
		ResponseEntity<profilDTO> ret= new ResponseEntity<profilDTO>(new profilDTO("","","","","",""), HttpStatus.NOT_FOUND);
		
		ret= new ResponseEntity<profilDTO>(new profilDTO(profil), HttpStatus.ACCEPTED);
		System.out.println(ret.getStatusCode());
		
		return ret;
	}
	
	@PostMapping("/register")
	public Boolean registracija(@RequestBody Profil profil){
		System.out.println(profil.getMail());
		System.out.println("Started registering");
		Boolean uspeh = loginServ.registracija(profil);
		if(uspeh == true) {
			return true;
		}else {
			return false;
		}

		
	}
	/*
	//Samo za fazu razvijanja i testiranja
	@GetMapping("/preporukaStari/{id}")
	public ResponseEntity<Collection<AranzmanResponseDTO>> preporukaStari(@PathVariable(value = "id") String email){//(@RequestHeader("Authorization") String authorizationHeader){
		//String token = authorizationHeader.substring(7);
	   // String email = generateJwt.extractEmail(token);
		ResponseEntity<Collection<AranzmanResponseDTO>>resp= new ResponseEntity<Collection<AranzmanResponseDTO>>(new ArrayList<AranzmanResponseDTO>(), HttpStatus.NOT_FOUND);
		ArrayList<AranzmanResponseDTO> lista= klRules.preporuciStariKlijent(email);
		if(lista.size()>0)
			resp=new ResponseEntity<Collection<AranzmanResponseDTO>>(lista, HttpStatus.OK);
		return resp;
	}*/

	/*@GetMapping("/preporukaKlijentu")
	public ResponseEntity<Collection<AranzmanResponseDTO>> preporukaKlijent(@RequestHeader("Authorization") String authorizationHeader){//(@RequestHeader("Authorization") String authorizationHeader){
		String token = authorizationHeader.substring(7);
		String email = generateJwt.extractEmail(token);
		int brOcena= oRep.findAllByKlijentId(email).size();
		ResponseEntity<Collection<AranzmanResponseDTO>>resp= new ResponseEntity<Collection<AranzmanResponseDTO>>(new ArrayList<AranzmanResponseDTO>(), HttpStatus.NOT_FOUND);

		if(brOcena>3) {
			ArrayList<AranzmanResponseDTO> lista= (ArrayList<AranzmanResponseDTO>) klRules.preporuciStariKlijent(email);
			if(lista.size()>0)
				resp=new ResponseEntity<Collection<AranzmanResponseDTO>>(lista, HttpStatus.OK);
		}else {
			Favoriti f= fRep.findByklijentEmail(email);
			if(f==null || f.getIzleti().size()<3 || f.getLokacije().size()<7) {
				ArrayList<Aranzman> lista= (ArrayList<Aranzman>) klRules.preporuciNeaut(false);
				if(lista.size()>0) {
					ArrayList<AranzmanResponseDTO> l= (ArrayList<AranzmanResponseDTO>) lista.stream().map(x-> new AranzmanResponseDTO(x)).collect(Collectors.toList());
					resp=new ResponseEntity<Collection<AranzmanResponseDTO>>(l, HttpStatus.OK);
				}
			}else {
				ArrayList<AranzmanResponseDTO> lista= (ArrayList<AranzmanResponseDTO>) klRules.preporuciKlijentu(email,f);
				if(lista.size()>0)
					resp=new ResponseEntity<Collection<AranzmanResponseDTO>>(lista, HttpStatus.OK);
			}
			
		}
		return resp;
	}*/
}
