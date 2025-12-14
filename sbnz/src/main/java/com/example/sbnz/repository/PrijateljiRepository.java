package com.example.sbnz.repository;

import java.util.Collection;

import org.springframework.data.mongodb.repository.MongoRepository;

import com.example.sbnz.model.Objava;
import com.example.sbnz.model.Prijatelji;

public interface PrijateljiRepository extends MongoRepository<Prijatelji, String>{
	Collection<Prijatelji> findAllByKorisnik1(String korisnik1);
	Collection<Prijatelji> findAllByKorisnik2(String korisnik2);
}
