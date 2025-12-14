import { Component } from '@angular/core';
import { Iznajmljivanje, StanjeAutomobila } from '../model/iznajmljivanje.model';
import { IznajmljivanjeService } from '../iznajmljivanje.service';
import { AuthService } from '../auth.service';
import { MatDialog } from '@angular/material/dialog';
import { CommonModule } from '@angular/common';
import { MaterialModule } from '../material/material.module';
import { IznajmljivanjeOtkazivanjeFormaComponent } from '../iznajmljivanje-otkazivanje-forma/iznajmljivanje-otkazivanje-forma.component';
import { IznajmljivanjeVracanjeFormaComponent } from '../iznajmljivanje-vracanje-forma/iznajmljivanje-vracanje-forma.component';

@Component({
  selector: 'app-iznajmljivanja',
  standalone: true,
  imports: [CommonModule, MaterialModule],
  templateUrl: './iznajmljivanja.component.html',
  styleUrl: './iznajmljivanja.component.css'
})
export class IznajmljivanjaComponent {
  korisnikId: string = '';
  iznajmljivanja: Iznajmljivanje[] = [];
  stanjeAutomobila = StanjeAutomobila;

  constructor(private service: IznajmljivanjeService, private authService: AuthService, public dialogIznajmljivanjeVracanjeRefForma: MatDialog, public dialogIznajmljivanjeOtkazivanjeForma: MatDialog) {
    this.getUser();
  }

  getUser(): void {
    this.authService.user$.subscribe(user => {
      this.korisnikId = user.id;

      this.getIznajmljivanja();
    });
  }

  getIznajmljivanja() {
    this.service.findAllForKorisnikId(this.korisnikId).subscribe(res => {
      this.iznajmljivanja = res;
    });
  }

  preuzmi(iznajmljivanje: Iznajmljivanje) {
    iznajmljivanje.vremePreuzimanja = new Date(Date.now());
    this.service.update(iznajmljivanje).subscribe(() => {
      this.getIznajmljivanja();
    });
  }

  otkazi(iznajmljivanje: Iznajmljivanje) {
    let dialogRef = this.dialogIznajmljivanjeOtkazivanjeForma.open(IznajmljivanjeOtkazivanjeFormaComponent);

    dialogRef.afterClosed().subscribe(data => {
      if (!data) return;

      iznajmljivanje.razlogOtkazivanja = data.razlogOtkazivanja;
      iznajmljivanje.vremeOtkazivanja = new Date(Date.now());

      this.service.update(iznajmljivanje).subscribe(() => {
        this.getIznajmljivanja();
      });
    })
  }

  vrati(iznajmljivanje: Iznajmljivanje) {
    let dialogRef = this.dialogIznajmljivanjeOtkazivanjeForma.open(IznajmljivanjeVracanjeFormaComponent);

    dialogRef.afterClosed().subscribe(data => {
      if (!data) return;

      iznajmljivanje.stanjeAutomobila = data.stanjeAutomobila;
      iznajmljivanje.vremeVracanja = new Date(Date.now());

      this.service.update(iznajmljivanje).subscribe(() => {
        this.getIznajmljivanja();
      });
    });
  }
}
