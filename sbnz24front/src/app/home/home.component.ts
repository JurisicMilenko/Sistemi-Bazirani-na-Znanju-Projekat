import { Component, OnInit, inject } from '@angular/core';
import { AuthService } from '../auth.service';
import { CommonModule } from '@angular/common';
import { Router } from '@angular/router';
import { RezervacijaService } from '../rezervacija.service';
import { RezervacijaKlijentFull } from '../model/rezervacijaKlijentFull.model';
import {MatTableModule} from '@angular/material/table';
import { MaterialModule } from '../material/material.module';
import { MatDialog } from '@angular/material/dialog';
import { OcenaFormaComponent } from '../ocena-forma/ocena-forma.component';
import { Aranzman } from '../model/aranzman.model';
import { AranzmanService } from '../aranzman.service';
import { Objava } from '../model/objava.model';
import { BehaviorSubject, Observable, tap } from 'rxjs';
import { HttpClient } from '@angular/common/http';
import { environment } from '../../env/environment';

@Component({
  selector: 'app-home',
  standalone: true,
  imports: [CommonModule, MatTableModule, MaterialModule], 
  templateUrl: './home.component.html',
  styleUrl: './home.component.css'
})
export class HomeComponent  {
  authService = inject(AuthService);
  objave: any;
  objaveSelf: any;
  objavePrijatelji: any;
  objavePreporuke: any;
  prijatelji: any;
  user?: any;
  rezService=inject(RezervacijaService);
  aServ=inject(AranzmanService);
  private http = inject(HttpClient);
  //za tebelu rez
  rezKlijent:RezervacijaKlijentFull[];
  displayedColumns: string[] = ['id', 'tekst', 'hashtagovi', 'lajkovi','kreator', 'datum', 'like', 'prijavi'];
  //za tabelu aranzmana koji pripadaju agentu
  aranzmani:Aranzman[];
  private router= inject(Router)
  ulogovan_korisnik = false;
  constructor(public dialogRefOcenaForma: MatDialog){
    this.rezKlijent=new Array<RezervacijaKlijentFull>();
    this.aranzmani=new Array<Aranzman>();
    this.authService.getCurrentAuthUser().subscribe({next: (r: any) => {
      this.user = r
      this.ulogovan_korisnik = true;
    },
    complete: () => {
      this.getPrijatelji().subscribe({next: (r: any) => {
      this.prijatelji = JSON.parse(JSON.stringify(r));
    },complete:() =>{
      this.get().subscribe((r: any) => {
      this.objave = JSON.parse(JSON.stringify(r));
      this.objaveSelf = JSON.parse(JSON.stringify(r));
      this.objavePrijatelji = JSON.parse(JSON.stringify(r));
      for(var i=0;i<r.length;i++){
        
        if(r[i].kreator  != this.user.mail){
          let index = this.objaveSelf.findIndex((o: any) => o.id === r[i].id);
          this.objaveSelf.splice(index, 1)
          
        }
        
      }
      for(var i=0;i<r.length;i++){
        
        if(!this.prijatelji.includes(r[i].kreator)){
          let index = this.objavePrijatelji.findIndex((o: any) => o.id === r[i].id);
          this.objavePrijatelji.splice(index, 1)
        }
        
      }
      
    });
      
    }});

    
  }
    });

  this.getPreporuke().subscribe((response) => {
        
          alert(response);
          this.objavePreporuke = response

        
      },error=>{ alert('Greska u preporuci');
    });
    
      
  }

  // constructor(){
  //   this.authService.login({
  //     email: 'john@mail.com',
  //     password: 'changeme'
  //   }).subscribe((r)=>{
  //     this.authService.getCurrentAuthUser().subscribe((r) => {
  //       console.log(r);
  //     })
  //   });
  // }qq

  logout() {
    this.authService.logout();
    this.ulogovan_korisnik=false;
  }
  login(){
    this.router.navigate(['/login']);
  }
  Like(element: any){
    this.addLike(element).subscribe((response) => {
        
          alert(response);
          

        
      },error=>{ alert('Greska');
    });
  }

  Prijavi(element: any){
    this.addPrijava(element).subscribe((response) => {
        
          alert(response);
          

        
      },error=>{ alert('Greska');
    });
  }

  Losi(){
    this.getLosi().subscribe((response) => {
        
          for(var i = 0; i < response.length;i++){
            alert(response[i].mail)
          }

        
      },error=>{ alert('Greska u preporuci');
    });
  }

  addLike(element: any):Observable<any> {
    var ocena = {korisnik: this.user.mail,objava: element.id}
    return this.http.post<any>(environment.apiHost+'ocene',ocena);
  }

  addPrijava(element: any):Observable<any> {
    return this.http.post<any>(environment.apiHost+'objave/prijavi',element);
  }

  get():Observable<any>{
      return this.http.get<any>(environment.apiHost+'objave');
  
    }

  getPrijatelji():Observable<any>{
      return this.http.get<any>(environment.apiHost+'prijatelji');
  
    }

   getPreporuke():Observable<any>{
      return this.http.get<any>(environment.apiHost+'objave/preporuke');
  
    } 
    getLosi():Observable<any>{
      return this.http.get<any>(environment.apiHost+'objave/losi');
  
    } 
  // refreshToken(){
  //   this.authService.refreshToken()?.subscribe(()=>{});
  // }

}
