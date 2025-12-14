package com.example.sbnz.services;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.sbnz.model.Objava;
import com.example.sbnz.model.Ocena;
import com.example.sbnz.repository.ObjavaRepository;
import com.example.sbnz.repository.OcenaRepository;

@Service
public class OcenaService {
	@Autowired
    private OcenaRepository repo;

    public Ocena save(Ocena objava) {
    	Ocena novaObjava = repo.save(objava);
    	return novaObjava;
    }
}	
