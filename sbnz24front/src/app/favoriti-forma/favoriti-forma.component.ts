import { Component } from '@angular/core';
import { FormBuilder, FormGroup, ReactiveFormsModule, Validators } from '@angular/forms';
import { MAT_DIALOG_DATA, MatDialogRef } from "@angular/material/dialog";
import { IzletTip } from '../model/izlet-tip.model';
import { Lokacija } from '../model/lokacija.model';
import { Izlet } from '../model/izlet.model';
import { MaterialModule } from '../material/material.module';
import { CommonModule } from '@angular/common';
import { MatSelectModule } from '@angular/material/select';
import { MatDatepickerModule } from '@angular/material/datepicker';
import { MatNativeDateModule } from '@angular/material/core';
import { Favoriti } from '../model/favoriti.model';
import { MatCheckboxChange, MatCheckboxModule } from '@angular/material/checkbox';

@Component({
  selector: 'app-favoriti-forma',
  standalone: true,
  imports: [MaterialModule, CommonModule, MatSelectModule, MatCheckboxModule, ReactiveFormsModule, MatDatepickerModule, MatNativeDateModule],
  templateUrl: './favoriti-forma.component.html',
  styleUrl: './favoriti-forma.component.css'
})
export class FavoritiFormaComponent {
  lokacije: Lokacija[] = [];
  izleti: IzletTip[] = [];
  izletTipOptions = Object.values(IzletTip);
  lokacijaOptions = Object.values(Lokacija);
  izabranaDestinacija?: Lokacija;

  constructor(public dialogRef: MatDialogRef<FavoritiFormaComponent>) {
  }

  dodajLokaciju() {
    if (this.izabranaDestinacija) {
      this.lokacije.push(this.izabranaDestinacija);
      this.lokacijaOptions = this.lokacijaOptions.filter(l => l != this.izabranaDestinacija);
      this.izabranaDestinacija = undefined;
    }
  }

  onCheckboxChange(event: MatCheckboxChange, izlet: IzletTip) {
    if (event.checked) {
      this.izleti.push(izlet);
    } else {
      this.izleti = this.izleti.filter(i => i != izlet);
    }
  }

  onSubmit() {
    let favoriti: Favoriti = {
      lokacije: this.lokacije,
      izleti: this.izleti
    }

    this.dialogRef.close(favoriti);
  }
}
