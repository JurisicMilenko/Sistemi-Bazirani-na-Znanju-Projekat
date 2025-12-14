package com.example.sbnz.services;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.sbnz.model.Objava;
import com.example.sbnz.model.Prijatelji;
import com.example.sbnz.repository.ObjavaRepository;
import com.example.sbnz.repository.PrijateljiRepository;

@Service
public class PrijateljiService {
	@Autowired
    private PrijateljiRepository repo;

    public Prijatelji save(Prijatelji objava) {
    	Prijatelji novaObjava = repo.save(objava);
    	return novaObjava;
    }
}
