package com.example.sbnz.repository;

import java.util.Collection;

import org.springframework.data.mongodb.repository.MongoRepository;

import com.example.sbnz.model.Blok;
import com.example.sbnz.model.Prijatelji;

public interface BlokRepository extends MongoRepository<Blok, String>{
	Collection<Blok> findAllByKorisnik1(String korisnik1);
	Collection<Blok> findAllByKorisnik2(String korisnik2);
}
