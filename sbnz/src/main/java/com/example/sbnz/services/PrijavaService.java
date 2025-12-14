package com.example.sbnz.services;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.sbnz.model.Objava;
import com.example.sbnz.model.Prijava;
import com.example.sbnz.repository.PrijateljiRepository;
import com.example.sbnz.repository.PrijavaRepository;

@Service
public class PrijavaService {
	@Autowired
	private PrijavaRepository prijavaRep;
	public Prijava save(Prijava objava) {
		Prijava novaObjava = prijavaRep.save(objava);
    	return novaObjava;
    }
}
