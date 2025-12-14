import { Injectable } from '@angular/core';
import { HttpClient } from '@angular/common/http';
import { RezervacijaKlijentFull } from './model/rezervacijaKlijentFull.model';
import { Observable } from 'rxjs';
import { environment } from '../env/environment';
import { RezervacijaNova } from './model/rezervacijaNova.model';

@Injectable({
  providedIn: 'root'
})
export class RezervacijaService {

  constructor(private http: HttpClient) { }

  getAllForKlijent() : Observable<RezervacijaKlijentFull[]>{
    return this.http.get<RezervacijaKlijentFull[]>(environment.apiHost+'rezervacija/getAllforUser')
  }
  novaRezervacija(r:RezervacijaNova ) : Observable<RezervacijaKlijentFull>{
    return this.http.post<RezervacijaKlijentFull>(environment.apiHost+'rezervacija/nova',r);
  }
  getById(id:string):Observable<RezervacijaKlijentFull>{
    return this.http.get<RezervacijaKlijentFull>(environment.apiHost+'rezervacija/details/'+id);
  }
  getAllForAranzman(id:string) : Observable<RezervacijaKlijentFull[]>{
    return this.http.get<RezervacijaKlijentFull[]>(environment.apiHost+'rezervacija/getAllForAranzman/'+id)
  }
  iznajmljivanjeAuta(id:string,nazivAutomobila:string): Observable<RezervacijaKlijentFull>{
    return this.http.put<RezervacijaKlijentFull>(environment.apiHost+'rezervacija/'+id+'/iznajmljivanje-auta',nazivAutomobila);
  }
}
