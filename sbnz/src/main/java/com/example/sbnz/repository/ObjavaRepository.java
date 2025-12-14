package com.example.sbnz.repository;

import java.util.Collection;
import java.util.Optional;

import org.springframework.data.mongodb.repository.MongoRepository;

import com.example.sbnz.model.Objava;
import com.example.sbnz.model.Profil;

public interface ObjavaRepository extends MongoRepository<Objava, String>{
	Collection<Objava> findAllByKreator(String email);
	Optional findById(String id);
}
