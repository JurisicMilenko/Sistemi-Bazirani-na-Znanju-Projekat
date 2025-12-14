package com.example.sbnz.controller;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.Collection;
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

import com.example.sbnz.DTOs.ObjavaDTO;
import com.example.sbnz.config.GenerateJwt;
import com.example.sbnz.model.Objava;
import com.example.sbnz.model.Prijava;
import com.example.sbnz.model.Profil;
import com.example.sbnz.repository.ObjavaRepository;
import com.example.sbnz.services.ObjaveService;
import com.example.sbnz.services.PrijavaService;

@RestController
@RequestMapping("/objave")
public class ObjaveController {
	@Autowired
	private ObjaveService objaveService;
	@Autowired
	private ObjavaRepository objaveRep;
	@Autowired
    private GenerateJwt generateJwt;
	@Autowired
	private PrijavaService prijavaService;
	
	@PostMapping("/create")
    public ResponseEntity<ObjavaDTO> createObjava(@RequestHeader("Authorization") String authorizationHeader, @RequestBody ObjavaDTO dto) {
        String token = authorizationHeader.substring(7);
        String email = generateJwt.extractEmail(token);
        
        Objava objava = new Objava();
        objava.setKreator(email);
        objava.setDatum(dto.getDatum());
        objava.setHashtagovi(dto.getHashtagovi());
        objava.setLajkovi(0);
        objava.setPrijava("");
        objava.setTekst(dto.getTekst());
        //ocena.setDatum(LocalDate.now()); //prebaceno u konstruktor samog objekta

        objava = objaveService.save(objava);

        if (objava == null) {
        	System.out.println("Objava = null?");
            return new ResponseEntity<>(HttpStatus.BAD_REQUEST);
        }
        System.out.println("Objava = not null?");
        ObjavaDTO objavaDTO = new ObjavaDTO(objava);
        
        return new ResponseEntity<>(objavaDTO, HttpStatus.CREATED);
    }
	
	@GetMapping
    public List<Objava> getObjave(){
		return objaveRep.findAll();
	}
	
	@GetMapping("/preporuke")
    public Collection<Objava> getPreporuke(@RequestHeader("Authorization") String authorizationHeader){
		String token = authorizationHeader.substring(7);
        String email = generateJwt.extractEmail(token);
		return objaveService.Preporuke(email);
	}
	
	@GetMapping("/losi")
    public Collection<Profil> getLosi(@RequestHeader("Authorization") String authorizationHeader){
		String token = authorizationHeader.substring(7);
        String email = generateJwt.extractEmail(token);
        Collection<Profil> losi = objaveService.Losi(email);
        //ArrayList<Profil> losi1 = (ArrayList<Profil>) losi;
        //System.out.println(losi1.get(0).getMail());
		return losi;
	}
	
	@PostMapping("/prijavi")
    public ResponseEntity<Prijava> createObjava(@RequestHeader("Authorization") String authorizationHeader, @RequestBody Objava dto) {
        String token = authorizationHeader.substring(7);
        String email = generateJwt.extractEmail(token);
        
        Prijava objava = new Prijava();
        objava.setObjava(dto);
        objava.setKreatorObjava(dto.getKreator());
        objava.setDate(LocalDate.from(LocalDateTime.now()));
        //ocena.setDatum(LocalDate.now()); //prebaceno u konstruktor samog objekta

        objava = prijavaService.save(objava);

        if (objava == null) {
        	System.out.println("Objava = null?");
            return new ResponseEntity<>(HttpStatus.BAD_REQUEST);
        }
        System.out.println("Objava = not null?");
        
        return new ResponseEntity<>(objava, HttpStatus.CREATED);
    }
	
	
}
