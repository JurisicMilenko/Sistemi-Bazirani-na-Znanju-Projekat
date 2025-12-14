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
@Component({
  selector: 'app-registration',
  standalone: true,
  imports: [ReactiveFormsModule,MaterialModule,CommonModule,MatSelectModule],
  templateUrl: './registration.component.html',
  styleUrl: './registration.component.css'
})
export class RegistrationComponent {

  registracijaForm: FormGroup;
  private auth=inject(AuthService);
  favoriti?: Favoriti;


  constructor(
    private fb: FormBuilder,
    private router: Router,
    public dialogFavoritiRefForma: MatDialog,
  ){
    this.registracijaForm= this.fb.group({
      sifra:['', Validators.required],
      lokacija:['', Validators.required],
      mail: ['', Validators.email],
      ime:['',Validators.required],
      prezime:['',Validators.required]
    });
  }

  dodajFavorite(): void {
    const dialogRef = this.dialogFavoritiRefForma.open(FavoritiFormaComponent);

    dialogRef.afterClosed().subscribe((result: any) => {
      if (result) {
        this.favoriti = result;
      }
    })
  }

  onSubmit() {
    
    if(this.registracijaForm.valid){alert('hi')
      const formData = this.registracijaForm.value;
      const reg : ProfilDTO={
        ime:formData.ime,
        prezime:formData.prezime,
        mail:formData.mail,
        sifra:formData.sifra,
        lokacija:formData.lokacija

      };
      alert(JSON.stringify(reg));
      this.auth.register(reg).subscribe((response) => {
        if(response==true){
          alert('Uspesna registracija');
          this.router.navigate(['/'])
        }else{
          alert('Neuspesna registracija');
        }
        
      },error=>{ alert('Greska');
    });
    }
  }
}
