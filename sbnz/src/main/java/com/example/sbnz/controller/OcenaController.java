package com.example.sbnz.controller;

import com.example.sbnz.DTOs.OcenaDTO;
import com.example.sbnz.DTOs.OcenaResponseDTO;
import com.example.sbnz.DTOs.ObjavaDTO;
import com.example.sbnz.config.GenerateJwt;
import com.example.sbnz.model.Objava;
import com.example.sbnz.model.Ocena;
import com.example.sbnz.repository.ObjavaRepository;
import com.example.sbnz.services.OcenaService;
import com.example.sbnz.services.ObjaveService;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;
import java.util.Optional;

@RestController
@RequestMapping("/ocene")
public class OcenaController {
    @Autowired
    private OcenaService service;

    @Autowired
    private ObjaveService serviceO;
    
    @Autowired
    private ObjavaRepository repO;
    
    @Autowired
    private GenerateJwt generateJwt;

    @PostMapping
    public ResponseEntity<Ocena> createOcena(@RequestHeader("Authorization") String authorizationHeader, @RequestBody OcenaDTO dto) {
        System.out.println("AAAAAAAAAA");
    	String token = authorizationHeader.substring(7);
        String email = generateJwt.extractEmail(token);

        Ocena ocena = new Ocena();
        ocena.setKreator(email);
        ocena.setObjava(dto.getObjava());
        //ocena.setDatum(LocalDate.now()); //prebaceno u konstruktor samog objekta
        System.out.println("Mail korisnika: " + email + "/nId objave" + dto.getObjava());
        ocena = service.save(ocena);

        if (ocena == null) {
            return new ResponseEntity<>(HttpStatus.BAD_REQUEST);
        }

        OcenaResponseDTO ocenaResponseDTO = new OcenaResponseDTO(ocena);
        
        Optional<Objava> ob = repO.findById(dto.getObjava());
        ob.get().setLajkovi(ob.get().getLajkovi()+1);
        if(serviceO.save(ob.get()) != null) {
        	return new ResponseEntity<>(ocena, HttpStatus.CREATED);
        }
        return new ResponseEntity<>(HttpStatus.BAD_REQUEST);
    }
}
