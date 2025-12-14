package com.example.sbnz.config.auth;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.authentication.AbstractAuthenticationToken;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.stereotype.Service;

import com.example.sbnz.config.GenerateJwt;
import com.example.sbnz.config.MyUserDetailsService;
import com.example.sbnz.dto.user.LoginDTO;
import com.example.sbnz.dto.user.LoginResponseDTO;
import com.example.sbnz.repository.KorisnikRepository;

@Service
public class AuthService {
	@Autowired private AuthenticationManager authenticationManager;
	@Autowired private MyUserDetailsService myUserDetailsService;
	@Autowired private GenerateJwt generateJwt;
	
	@Autowired KorisnikRepository kRep;
	
//	public LoginResponseDTO authenticate(LoginDTO dto) {
//		authenticationManager.authenticate(new UsernamePasswordAuthenticationToken(dto.getEmail(), dto.getPassword()));
//		kRep.findByEmail(dto.getEmail()).
//		
//	}
}
