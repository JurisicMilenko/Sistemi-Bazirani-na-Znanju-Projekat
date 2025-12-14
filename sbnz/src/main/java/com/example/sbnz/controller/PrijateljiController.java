package com.example.sbnz.controller;

import java.util.ArrayList;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestHeader;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.sbnz.DTOs.PrijateljiDTO;
import com.example.sbnz.config.GenerateJwt;
import com.example.sbnz.model.Blok;
import com.example.sbnz.model.Objava;
import com.example.sbnz.model.Prijatelji;
import com.example.sbnz.repository.BlokRepository;
import com.example.sbnz.repository.PrijateljiRepository;
import com.example.sbnz.services.BlokService;
import com.example.sbnz.services.OcenaService;
import com.example.sbnz.services.PrijateljiService;

@RestController
@RequestMapping("/prijatelji")
public class PrijateljiController {
	@Autowired
    private PrijateljiService service;
	
	@Autowired
	private PrijateljiRepository prijateljiRep;
	
	@Autowired
    private BlokService blokService;
	
	@Autowired
	private BlokRepository blokRep;
	
    @Autowired
    private GenerateJwt generateJwt;

    @PostMapping
    public ResponseEntity<Prijatelji> createOcena(@RequestHeader("Authorization") String authorizationHeader, @RequestBody PrijateljiDTO dto) {
        String token = authorizationHeader.substring(7);
        String email = generateJwt.extractEmail(token);

        Prijatelji prijatelji = new Prijatelji();
        prijatelji.setKorisnik1(email);
        prijatelji.setKorisnik2(dto.getKorisnik2());
        //ocena.setDatum(LocalDate.now()); //prebaceno u konstruktor samog objekta
        System.out.println("Osoba 1: " + prijatelji.getKorisnik1() + " Osoba 2: " + prijatelji.getKorisnik2());
        prijatelji = service.save(prijatelji);

        if (prijatelji == null) {
            return new ResponseEntity<>(HttpStatus.BAD_REQUEST);
        }


        return new ResponseEntity<>(prijatelji, HttpStatus.CREATED);
    }
    
    @PostMapping("/blok")
    public ResponseEntity<Blok> createBlok(@RequestHeader("Authorization") String authorizationHeader, @RequestBody PrijateljiDTO dto) {
        String token = authorizationHeader.substring(7);
        String email = generateJwt.extractEmail(token);

        Blok prijatelji = new Blok();
        prijatelji.setKorisnik1(email);
        prijatelji.setKorisnik2(dto.getKorisnik2());
        //ocena.setDatum(LocalDate.now()); //prebaceno u konstruktor samog objekta
        System.out.println("Osoba 1: " + prijatelji.getKorisnik1() + " Osoba 2: " + prijatelji.getKorisnik2());
        prijatelji = blokService.save(prijatelji);

        if (prijatelji == null) {
            return new ResponseEntity<>(HttpStatus.BAD_REQUEST);
        }


        return new ResponseEntity<>(prijatelji, HttpStatus.CREATED);
    }
    
    @GetMapping
    public List<String> getPrijatelji(@RequestHeader("Authorization") String authorizationHeader){
    	String token = authorizationHeader.substring(7);
        String email = generateJwt.extractEmail(token);
    	
    	List<Prijatelji> svi = prijateljiRep.findAll();
    	List<String> moji = new ArrayList<String>();
    	
    	for(int i = 0; i < svi.size(); i++) {
    		if(svi.get(i).getKorisnik1().equals(email)) {
    			moji.add(svi.get(i).getKorisnik2());
    		}else if(svi.get(i).getKorisnik2().equals(email)) {
    			moji.add(svi.get(i).getKorisnik1());
    		}
    	}
    	
    	return moji;
	}
}
