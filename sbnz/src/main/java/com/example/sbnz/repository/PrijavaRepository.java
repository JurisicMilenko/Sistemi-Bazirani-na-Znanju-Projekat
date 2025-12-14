package com.example.sbnz.repository;

import org.springframework.data.mongodb.repository.MongoRepository;

import com.example.sbnz.model.Ocena;
import com.example.sbnz.model.Prijatelji;
import com.example.sbnz.model.Prijava;

public interface PrijavaRepository extends MongoRepository<Prijava, String>{
	public Prijava findByObjava(String objava);
}
