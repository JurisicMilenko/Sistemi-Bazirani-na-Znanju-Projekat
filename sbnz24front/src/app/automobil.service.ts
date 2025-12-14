import { Injectable } from '@angular/core';
import { environment } from '../env/environment';
import { Automobil } from './model/automobil.model';
import { Observable } from 'rxjs';
import { HttpClient } from '@angular/common/http';

@Injectable({
  providedIn: 'root'
})
export class AutomobilService {

  constructor(private http: HttpClient) { }

  getAll(): Observable<Automobil[]> {
    return this.http.get<Automobil[]>(environment.autoApiHost + 'auto/getAll');
  }

  get(id: string): Observable<Automobil> {
    return this.http.get<Automobil>(environment.autoApiHost + 'auto/' + id);
  }
}
