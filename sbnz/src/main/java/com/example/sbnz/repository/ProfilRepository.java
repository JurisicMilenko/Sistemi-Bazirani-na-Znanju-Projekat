package com.example.sbnz.repository;

import org.springframework.data.mongodb.repository.MongoRepository;

import com.example.sbnz.DTOs.profilDTO;
import com.example.sbnz.model.Profil;

public interface ProfilRepository extends MongoRepository<Profil, String>{
	public Profil findByMail(String mail);
	public Profil getOneByMail(String mail);
	public Profil save(Profil profil);
}
