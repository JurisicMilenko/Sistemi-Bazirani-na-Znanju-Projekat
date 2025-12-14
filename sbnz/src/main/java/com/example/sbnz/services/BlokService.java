package com.example.sbnz.services;

import java.time.LocalDate;
import java.time.LocalDateTime;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.sbnz.model.Blok;
import com.example.sbnz.model.Prijatelji;
import com.example.sbnz.repository.BlokRepository;
import com.example.sbnz.repository.PrijateljiRepository;

@Service
public class BlokService {
	@Autowired
    private BlokRepository repo;

    public Blok save(Blok objava) {
    	objava.setDate(LocalDate.from(LocalDateTime.now()));
    	Blok novaObjava = repo.save(objava);
    	return novaObjava;
    }
}
