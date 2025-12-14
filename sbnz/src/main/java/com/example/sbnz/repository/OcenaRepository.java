package com.example.sbnz.repository;

import org.springframework.data.mongodb.repository.MongoRepository;

import com.example.sbnz.model.Ocena;
import com.example.sbnz.model.Prijatelji;
import com.example.sbnz.model.Profil;

public interface OcenaRepository extends MongoRepository<Ocena, String>{
	public Ocena findByKreator(String korisnik);
	public Ocena findByObjava(String objava);
}
