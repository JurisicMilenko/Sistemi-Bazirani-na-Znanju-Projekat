import { HttpClient } from '@angular/common/http';
import { Injectable } from '@angular/core';
import { Aranzman } from './model/aranzman.model';
import { Observable } from 'rxjs';
import { environment } from '../env/environment';

@Injectable({
  providedIn: 'root'
})
export class AranzmanService {
 
  constructor(private http: HttpClient) { }

  getAll(): Observable<Aranzman[]> {
    return this.http.get<Aranzman[]>(environment.apiHost + 'aranzmani');
  }

  getById(id: string): Observable<Aranzman> {
    return this.http.get<Aranzman>(environment.apiHost + 'aranzmani/' + id);
  }

  add(aranzman: Aranzman): Observable<Aranzman> {
    return this.http.post<Aranzman>(environment.apiHost + 'aranzmani', aranzman);
  }

  getPreporuceniZaNeautentifikovanog(): Observable<Aranzman[]> {
    return this.http.get<Aranzman[]>(environment.apiHost + "aranzmani/preporuka");
  }

  getAllForVlasnik():Observable<Aranzman[]>{
    return this.http.get<Aranzman[]>(environment.apiHost+'aranzmani/getAllforUser');
  }
  getPreporukaKlijent():Observable<Aranzman[]>{
    return this.http.get<Aranzman[]>(environment.apiHost+'preporukaKlijentu');
  }
}
