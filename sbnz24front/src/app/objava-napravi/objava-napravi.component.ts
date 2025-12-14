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
  selector: 'app-objava-napravi',
  standalone: true,
  imports: [ReactiveFormsModule,MaterialModule,CommonModule,MatSelectModule],
  templateUrl: './objava-napravi.component.html',
  styleUrl: './objava-napravi.component.css'
})
export class ObjavaCreationComponent {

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
      tekst:['', Validators.required],
      hashtagovi:['', Validators.required],
    });
  }

  onSubmit() {
    
    if(this.registracijaForm.valid){
      const formData = this.registracijaForm.value;
      var tagovi = formData.hashtagovi.split(" ")
      
      
      const reg : Objava={
        tekst:formData.tekst,
        datum:new Date(),
        hashtagovi:tagovi,
        lajkovi:0,
        prijava:"",
        profil:this.user.id


      };
      alert(JSON.stringify(reg));
      this.add(reg).subscribe((response) => {
        
          alert(response.status);
          this.router.navigate(['/'])

        
      },error=>{ alert('Greska');
    });
    }
  }
  add(reg:Objava):Observable<any>{
      return this.http.post<any>(environment.apiHost+'objave/create', reg);
  
    }
}

