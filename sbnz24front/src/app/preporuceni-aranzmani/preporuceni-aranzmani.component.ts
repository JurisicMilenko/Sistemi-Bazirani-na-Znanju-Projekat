import { AfterViewInit, Component } from '@angular/core';
import { Aranzman } from '../model/aranzman.model';
import { AranzmanService } from '../aranzman.service';
import { AuthService } from '../auth.service';
import { CommonModule } from '@angular/common';
import { MaterialModule } from '../material/material.module';
import { RouterModule } from '@angular/router';
import { User } from '../model/user.model';

@Component({
  selector: 'app-preporuceni-aranzmani',
  standalone: true,
  imports: [CommonModule, MaterialModule, RouterModule],
  templateUrl: './preporuceni-aranzmani.component.html',
  styleUrl: './preporuceni-aranzmani.component.css'
})
export class PreporuceniAranzmaniComponent {
  public korisnik: User = {
    id: '',
    username: '',
    email: ''
  };
  public preporuceniAranzmani: Aranzman[] = []

  constructor(private service: AranzmanService, private authService: AuthService) {
    this.getUser();
  }

  getPreporuceniAranzmaniZaNeautentifikovanogKorisnika(): void {
    this.service.getPreporuceniZaNeautentifikovanog().subscribe(aranzmani => this.preporuceniAranzmani = aranzmani);
  }
  getPreporukaKlijentu():void{
    this.service.getPreporukaKlijent().subscribe(aranzmani=>this.preporuceniAranzmani=aranzmani);
  }

  getUser(): void {
    this.authService.user$.subscribe(user => {
      this.korisnik = user;

      if (!this.korisnik.email) {
        this.getPreporuceniAranzmaniZaNeautentifikovanogKorisnika();
      } else {
        this.getPreporukaKlijentu();
      }
    });
  }

}
