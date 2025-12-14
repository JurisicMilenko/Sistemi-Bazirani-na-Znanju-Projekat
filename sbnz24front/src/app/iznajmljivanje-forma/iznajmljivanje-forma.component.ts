import { Component, Inject } from '@angular/core';
import { MaterialModule } from '../material/material.module';
import { CommonModule } from '@angular/common';
import { MatSelectModule } from '@angular/material/select';
import { FormBuilder, FormGroup, FormsModule, ReactiveFormsModule, Validators } from '@angular/forms';
import { MatDatepickerModule } from '@angular/material/datepicker';
import { MatNativeDateModule } from '@angular/material/core';
import { MAT_DIALOG_DATA, MatDialogRef } from '@angular/material/dialog';
import { Iznajmljivanje } from '../model/iznajmljivanje.model';
import { IznajmljivanjeService } from '../iznajmljivanje.service';
import { MatCardModule } from '@angular/material/card';
import { AuthService } from '../auth.service';
import { RezervacijaService } from '../rezervacija.service';

@Component({
  selector: 'app-iznajmljivanje-forma',
  standalone: true,
  imports: [MaterialModule, CommonModule, MatSelectModule, FormsModule, MatCardModule, MatDatepickerModule, ReactiveFormsModule, MatNativeDateModule],
  templateUrl: './iznajmljivanje-forma.component.html',
  styleUrl: './iznajmljivanje-forma.component.css'
})
export class IznajmljivanjeFormaComponent {
  autoId: string = '';
  nazivAutomobila: string = '';
  korisnikId: string = '';
  korisnikPunoIme: string = '';
  vremeZakazivanjaDate: Date | null = null;
  vremeZakazivanjaTime: string = '00:00';
  vremeRokaZaVracanjeDate: Date | null = null;
  vremeRokaZaVracanjeTime: string = '00:00';
  rezervacije: string[] = [];
  rezervacijaId: string | null = null;


  constructor(@Inject(MAT_DIALOG_DATA) public data: any, private service: IznajmljivanjeService, private authService: AuthService, private rezervacijaService: RezervacijaService, public dialogRef: MatDialogRef<IznajmljivanjeFormaComponent>) {
    this.autoId = data.automobilId;
    this.nazivAutomobila = data.nazivAutomobila;
    this.getUser();
    this.getRezervacije();
  }

  onSubmit(): void {
    const formData: Iznajmljivanje = {
      autoId: this.autoId,
      nazivAutomobila: this.nazivAutomobila,
      korisnikId: this.korisnikId,
      korisnikPunoIme: this.korisnikPunoIme,
      vremeZakazivanja: this.combineDateAndTime(this.vremeZakazivanjaDate, this.vremeZakazivanjaTime)!,
      vremeRokaZaVracanje: this.combineDateAndTime(this.vremeRokaZaVracanjeDate, this.vremeRokaZaVracanjeTime)!
    }

    if (!formData.vremeZakazivanja || !formData.vremeRokaZaVracanje || !this.rezervacijaId) return;

    this.service.create(formData).subscribe(() => {
      this.rezervacijaService.iznajmljivanjeAuta(this.rezervacijaId!, this.nazivAutomobila).subscribe(() => {
        this.dialogRef.close();
      });
    });
  }

  getUser(): void {
    this.authService.user$.subscribe(user => {
      this.korisnikId = user.id;
      this.korisnikPunoIme = user.username;
    });
  }

  getRezervacije(): void {
    this.rezervacijaService.getAllForKlijent().subscribe(res => {
      this.rezervacije = res.map(r => r.id);
    });
  }

  combineDateAndTime(date: Date | null, time: string | null): Date | null {
    if (!date || !time) return null;
    const [hours, minutes] = time.split(':').map(Number);
    const result = new Date(date);
    result.setHours(hours);
    result.setMinutes(minutes);
    return result;
  }
}
