package com.example.sbnz.services;

import com.example.sbnz.drools.ObjaveRulesService;
import com.example.sbnz.model.Objava;
import com.example.sbnz.model.Profil;
import com.example.sbnz.repository.ObjavaRepository;
import com.example.sbnz.repository.OcenaRepository;

import java.util.Collection;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class ObjaveService {
    @Autowired
    private ObjavaRepository repo;
    @Autowired
    private ObjaveRulesService objaveRu;

    public Objava save(Objava objava) {
    	Objava novaObjava = repo.save(objava);
    	return novaObjava;
    }
    
    public Collection<Objava> Preporuke(String korisnik) {
        return objaveRu.preporuci(korisnik);
    }
    public Collection<Profil> Losi(String korisnik) {
        return objaveRu.losi(korisnik);
    }
}
