import { HttpClient } from '@angular/common/http';
import { Injectable, inject } from '@angular/core';
import { Router } from '@angular/router';
import { jwtDecode } from 'jwt-decode';
import { BehaviorSubject, Observable, tap } from 'rxjs';
import { User } from './model/user.model';
import { Registracija, RegistracijaResponse } from './model/registracija.model';
import { ProfilDTO } from './model/registracija.model';
import { environment } from '../env/environment';

@Injectable({
  providedIn: 'root'
})
export class AuthService {
  user$ = new BehaviorSubject<User>({ id: "", username: "", email: "" });

  private readonly JWT_TOKEN = 'JWT_TOKEN'

  private router= inject(Router)
  private http = inject(HttpClient);

  constructor() { }

  login(user:{
    email: string,  password: string
  }): Observable<any>{
    //return this.http.post('/api/login', user).pipe(
      return this.http.post('http://localhost:8082/authenticate', user).pipe(
      //tap(tokens=>this.doLoginUser(user.username, tokens))
      tap((tokens: any)=>this.doLoginUser(user.email, JSON.stringify(tokens)))
    )
  }

  private doLoginUser(email: string, tokens: any){
    this.storeJwtToken(tokens);

    this.getCurrentAuthUser().subscribe((user: any) => {
      let userCast: User = user
      this.user$.next(userCast);
    });
  }

  private storeJwtToken(jwt: string){
    localStorage.setItem(this.JWT_TOKEN, jwt);
  }

  logout() {
    localStorage.removeItem(this.JWT_TOKEN);
    this.user$.next({ id: "", username: "", email: "" });
    //this.router.navigate(['/login']);
    this.router.navigate(['/']);
  }

  checkIfUserExists(): void {
    const accessToken = this.getJwtToken();

    if (accessToken == null) {
      return;
    }

    this.getCurrentAuthUser().subscribe((user: any) => {
      let userCast: User = user
      this.user$.next(userCast);
    });
  }

  getJwtToken(): string | null {  
    let tokens: string = localStorage.getItem('JWT_TOKEN')!;
    if(!tokens || tokens == "null") return null;
    const token= JSON.parse(tokens).access_token;
    return token;
   }

  getCurrentAuthUser(): any {
    let token = localStorage.getItem(this.JWT_TOKEN);
    return this.http.get('http://localhost:8082/getUser',{
      headers:{
        Authorization: 'Bearer ' + token,
      },
    });
  }

  isLoggedIn(){
    //return this.isAuthenticatedSubject.value;
    return !!localStorage.getItem(this.JWT_TOKEN)
  }

  isTokenExpired(){
    const tokens = localStorage.getItem(this.JWT_TOKEN);
    if(!tokens) return true;
    const token= JSON.parse(tokens).access_token;
    const decoded = jwtDecode(token);
    if(!decoded.exp) return true;
    const expirationDate = decoded.exp * 1000
    const now = new Date().getTime();

    return expirationDate<now;
  }

  // refreshToken(){
  //   let tokens:any =localStorage.getItem(this.JWT_TOKEN);
  //   if(!tokens) return;
  //   tokens=JSON.parse(tokens);
  //   let refreshToken=tokens.refresh_token;
  //   return this.http.post<any>('https://api.escuelajs.co/api/v1/auth/refresh-token',{
  //     "refreshToken": refreshToken
  //   }).pipe(
  //     tap((tokens:any)=> this.storeJwtToken(JSON.stringify(tokens))))
  //   ;
  // }

  register(reg:ProfilDTO):Observable<any>{
    return this.http.post<any>(environment.apiHost+'register', reg);

  }
}
