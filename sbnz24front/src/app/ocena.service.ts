import { HttpClient } from '@angular/common/http';
import { Injectable } from '@angular/core';
import { Observable } from 'rxjs';
import { environment } from '../env/environment';
import { Aranzman } from './model/aranzman.model';
import { Ocena } from './model/ocena.model';

@Injectable({
  providedIn: 'root'
})
export class OcenaService {
  
  constructor(private http: HttpClient) { }

  add(ocena: Ocena): Observable<Ocena> {
    return this.http.post<Ocena>(environment.apiHost + 'ocene', ocena);
  }
}
