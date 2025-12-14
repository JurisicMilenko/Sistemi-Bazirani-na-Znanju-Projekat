package com.example.sbnz.repository;

import org.springframework.data.mongodb.repository.MongoRepository;

import com.example.sbnz.model.Korisnik;
public interface KorisnikRepository extends MongoRepository<Korisnik, String>{

	public Korisnik findByEmail(String email);
	public Korisnik getOneByEmail(String email);
	
}
