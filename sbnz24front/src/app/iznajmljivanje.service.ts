import { HttpClient } from '@angular/common/http';
import { Injectable } from '@angular/core';
import { Iznajmljivanje } from './model/iznajmljivanje.model';
import { Observable } from 'rxjs';
import { environment } from '../env/environment';

@Injectable({
  providedIn: 'root'
})
export class IznajmljivanjeService {

  constructor(private http: HttpClient) { }

  findAllForAutomobilId(automobilId: string): Observable<Iznajmljivanje[]> {
    return this.http.get<Iznajmljivanje[]>(environment.autoApiHost + 'iznajmljivanja/automobili/' + automobilId);
  }

  findAllForKorisnikId(korisnikId: string): Observable<Iznajmljivanje[]> {
    return this.http.get<Iznajmljivanje[]>(environment.autoApiHost + 'iznajmljivanja/korisnici/' + korisnikId);
  }

  create(iznajmljivanje: Iznajmljivanje): Observable<Iznajmljivanje> {
    return this.http.post<Iznajmljivanje>(environment.autoApiHost + 'iznajmljivanja', iznajmljivanje);
  }

  update(iznajmljivanje: Iznajmljivanje): Observable<Iznajmljivanje> {
    return this.http.put<Iznajmljivanje>(environment.autoApiHost + 'iznajmljivanja', iznajmljivanje);
  }
}
