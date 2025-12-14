package com.example.sbnz.drools;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.ZoneId;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.Date;

import com.example.sbnz.config.*;
import org.kie.api.runtime.KieContainer;
import org.kie.api.runtime.KieSession;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.sbnz.drools.model.DetektovaniKorisnici;
import com.example.sbnz.drools.model.KorisnikoviTagovi;
import com.example.sbnz.drools.model.ObjavaPopularnost;
import com.example.sbnz.model.Blok;
import com.example.sbnz.model.Objava;
import com.example.sbnz.model.Ocena;
import com.example.sbnz.model.Prijatelji;
import com.example.sbnz.model.Prijava;
import com.example.sbnz.model.Profil;
import com.example.sbnz.repository.BlokRepository;
import com.example.sbnz.repository.ObjavaRepository;
import com.example.sbnz.repository.OcenaRepository;
import com.example.sbnz.repository.PrijateljiRepository;
import com.example.sbnz.repository.PrijavaRepository;
import com.example.sbnz.repository.ProfilRepository;
import com.example.sbnz.drools.model.PreporuceneObjave;

@Service
public class ObjaveRulesService {
	@Autowired private KieContainer kieContainer;
	@Autowired private ProfilRepository profilRepository;
	@Autowired private ObjavaRepository objavaRepository;
	@Autowired private PrijateljiRepository prijateljiRepository;
	@Autowired private OcenaRepository ocenaRepository;
	@Autowired private BlokRepository blokRepository;
	@Autowired private PrijavaRepository prijavaRepository;
	
	public void test(Objava objava) {
        KieSession kieSession = kieContainer.newKieSession();
        //kieSession.setGlobal("klijent", k);
        kieSession.insert(objava);
        kieSession.fireAllRules();
        kieSession.dispose();
       // System.out.println( rideFare.getTotalFare());
    }
	public Collection<Objava> preporuci(String korisnik){
		if(prijateljiRepository.findAllByKorisnik1(korisnik).size()!=0 || prijateljiRepository.findAllByKorisnik2(korisnik).size()!=0) {
			return preporuciObjaveNeNovi(korisnik);
		}else {
			return preporuciObjaveNovi(korisnik); 
		}
		
	}
	public Collection<Objava> preporuciObjaveNeNovi(String korisnik){
		System.out.println("PREPORUCIVANJE ZA STARE KORISNIKE");
		KieSession kieSession = kieContainer.newKieSession();
        

        LocalDate juce = LocalDate.from(LocalDateTime.now().minusHours(24));
        System.out.println(juce);
        kieSession.getGlobals().set("pre24h", juce);
        kieSession.getGlobals().set("korisnikMail", korisnik);
        ArrayList<Objava> objave= (ArrayList<Objava>) objavaRepository.findAll();
        for(Objava objava: objave) {
        	kieSession.insert(objava);
        	kieSession.insert(new ObjavaPopularnost(objava));
        	for (String tag : objava.getHashtagovi()) {
                kieSession.insert(tag);
            }
        }
        
        KorisnikoviTagovi tagovi = new KorisnikoviTagovi();
        
        //Tagovi koje je korisnik koristio u svojim postovima
        for(Objava objava : objave) {
        	if(objava.getKreator().equals(korisnik)) {
        		for(String tag : objava.getHashtagovi()) {
        			if(!tagovi.getTagovi().contains(tag)) {
        			tagovi.addTag(tag);
        			System.out.println(tag);
        			}
        		}
        	}
        }
        ArrayList<Ocena> ocene = (ArrayList<Ocena>) ocenaRepository.findAll();
        for(Ocena ocena : ocene) {
        	kieSession.insert(ocena);
        }
        for(Objava objava : objave) {
        	for(Ocena ocena : ocene) {
        		if(ocena.getObjava() == objava.getId() && ocena.getKreator() == korisnik) {
        			for(String tag : objava.getHashtagovi()) {
        			if(!tagovi.getTagovi().contains(tag)) {
        			tagovi.addTag(tag);
        			System.out.println(tag);
        			}
        		}
        		}
        		
        	}
        		
        	
        }
        
        kieSession.insert(tagovi);
        PreporuceneObjave preporuke = new PreporuceneObjave();
        kieSession.insert(preporuke);
        
        kieSession.getAgenda().getAgendaGroup("Stari").setFocus();
        kieSession.fireAllRules();
        kieSession.dispose();
        
		return preporuke.getPreporuke();
	}
	
	public Collection<Objava> preporuciObjaveNovi(String korisnik){
		System.out.println("PREPORUCIVANJE ZA NOVE KORISNIKE");
		KieSession kieSession = kieContainer.newKieSession();
        

        LocalDate nakljuce = LocalDate.from(LocalDateTime.now().minusHours(72));
        System.out.println(nakljuce);
        kieSession.getGlobals().set("pre72h", nakljuce);
		
        kieSession.getGlobals().set("korisnikMail", korisnik);
        ArrayList<Objava> objave= (ArrayList<Objava>) objavaRepository.findAll();
        for(Objava objava: objave) {
        	kieSession.insert(objava);
        	kieSession.insert(new ObjavaPopularnost(objava));
        	for (String tag : objava.getHashtagovi()) {
                kieSession.insert(tag);
            }
        }
        
        KorisnikoviTagovi tagovi = new KorisnikoviTagovi();
        
        ArrayList<Ocena> ocene = (ArrayList<Ocena>) ocenaRepository.findAll();
        //Tagovi koje je korisnik lajkovao
        for(Objava objava : objave) {
        	for(Ocena ocena : ocene) {
        		if(ocena.getObjava() == objava.getId() && ocena.getKreator() == korisnik) {
        			for(String tag : objava.getHashtagovi()) {
        			if(!tagovi.getTagovi().contains(tag)) {
        			tagovi.addTag(tag);
        			System.out.println(tag);
        			}
        		}
        		}
        		
        	}
        		
        	
        }
        
        kieSession.insert(tagovi);
        PreporuceneObjave preporuke = new PreporuceneObjave();
        kieSession.insert(preporuke);
        
        for(Ocena ocena : ocene) {
        	kieSession.insert(ocena);
        }
        ArrayList<Profil> profili = (ArrayList<Profil>) profilRepository.findAll();
        for(Profil profil : profili) {
        	kieSession.insert(profil);
        }
        
        
        kieSession.getAgenda().getAgendaGroup("Novi").setFocus();
        kieSession.fireAllRules();
        kieSession.dispose();
        
		return preporuke.getPreporuke();
	}
	
	public Collection<Profil> losi(String korisnik){
		System.out.println("LOSI KORISNICI");
		KieSession kieSession = kieContainer.newKieSession();
        

		LocalDate juce = LocalDate.from(LocalDateTime.now().minusHours(24));
        System.out.println(juce);
        kieSession.getGlobals().set("pre24h", juce);
		
        LocalDate prekjuce = LocalDate.from(LocalDateTime.now().minusHours(48));
        System.out.println(prekjuce);
        kieSession.getGlobals().set("pre48h", prekjuce);
        
        ArrayList<Objava> objave= (ArrayList<Objava>) objavaRepository.findAll();
        for(Objava objava: objave) {
        	kieSession.insert(objava);
        	kieSession.insert(new ObjavaPopularnost(objava));
        	for (String tag : objava.getHashtagovi()) {
                kieSession.insert(tag);
            }
        }
        
        DetektovaniKorisnici detektovani = new DetektovaniKorisnici();
        kieSession.insert(detektovani);
        
        ArrayList<Ocena> ocene = (ArrayList<Ocena>) ocenaRepository.findAll();
        for(Ocena ocena : ocene) {
        	kieSession.insert(ocena);
        }
        ArrayList<Profil> profili = (ArrayList<Profil>) profilRepository.findAll();
        for(Profil profil : profili) {
        	kieSession.insert(profil);
        }
        ArrayList<Blok> blokovi = (ArrayList<Blok>) blokRepository.findAll();
        for(Blok blok : blokovi) {
        	kieSession.insert(blok);
        }
        ArrayList<Prijava> prijave = (ArrayList<Prijava>) prijavaRepository.findAll();
        for(Prijava prijava : prijave) {
        	kieSession.insert(prijava);
        }
        
        
        kieSession.getAgenda().getAgendaGroup("Losi").setFocus();
        kieSession.fireAllRules();
        kieSession.dispose();
        
		return detektovani.getKorisnici();
	}
}
