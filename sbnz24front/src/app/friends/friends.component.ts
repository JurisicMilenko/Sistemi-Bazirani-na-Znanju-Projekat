import { Component, inject } from '@angular/core';
import { FormBuilder, FormGroup, Validators,ReactiveFormsModule } from '@angular/forms';
import { Router } from '@angular/router';
import { MaterialModule } from '../material/material.module';
import { CommonModule, formatDate } from '@angular/common';
import { MatSelectModule } from '@angular/material/select';
import { KorisnikTip } from '../model/korisnikTip.model';
import { ProfilDTO } from '../model/registracija.model';
import { AuthService } from '../auth.service';
import { error } from 'console';
import { FavoritiFormaComponent } from '../favoriti-forma/favoriti-forma.component';
import { Favoriti } from '../model/favoriti.model';
import { MatDialog } from '@angular/material/dialog';
import { Objava } from '../model/objava.model';
import { BehaviorSubject, Observable, tap } from 'rxjs';
import { HttpClient } from '@angular/common/http';
import { environment } from '../../env/environment';

@Component({
  selector: 'app-friends',
  standalone: true,
  imports: [ReactiveFormsModule,MaterialModule,CommonModule,MatSelectModule],
  templateUrl: './friends.component.html',
  styleUrl: './friends.component.css'
})
export class FriendComponent {

  registracijaForm: FormGroup;
  private auth=inject(AuthService);
  private http = inject(HttpClient);
  user:any;
  constructor(
    private fb: FormBuilder,
    private router: Router,
    public dialogFavoritiRefForma: MatDialog,
  ){
    this.auth.getCurrentAuthUser().subscribe((r: any) => {
      this.user = r
      });
    this.registracijaForm= this.fb.group({
      prijatelj:['', Validators.required],
    });
  }

  onSubmit() {
    
    if(this.registracijaForm.valid){
      const formData = this.registracijaForm.value;      
      
      var novi = {korisnik1: null, korisnik2: formData.prijatelj}
      alert(JSON.stringify(novi));
      this.add(novi).subscribe((response) => {
        
          alert(response);
          this.router.navigate(['/'])

        
      },error=>{ alert('Greska');
    });
    }
  }
  Blok(){
    if(this.registracijaForm.valid){
      const formData = this.registracijaForm.value;      
      
      var novi = {korisnik1: null, korisnik2: formData.prijatelj}
      alert(JSON.stringify(novi));
      this.block(novi).subscribe((response) => {
        
          alert(response);
          this.router.navigate(['/'])

        
      },error=>{ alert('Greska');
    });
    }
  }

  add(novi:any):Observable<any>{
      return this.http.post<any>(environment.apiHost+'prijatelji', novi);
  
    }

    block(novi:any):Observable<any>{
      return this.http.post<any>(environment.apiHost+'prijatelji/blok', novi);
  
    }
}

