import { Component } from '@angular/core';
import { MaterialModule } from '../material/material.module';
import { CommonModule } from '@angular/common';
import { MatSelectModule } from '@angular/material/select';
import { FormsModule, ReactiveFormsModule } from '@angular/forms';
import { MatCardModule } from '@angular/material/card';
import { MatDatepickerModule } from '@angular/material/datepicker';
import { MatNativeDateModule } from '@angular/material/core';
import { MatDialogRef } from '@angular/material/dialog';
import { StanjeAutomobila } from '../model/iznajmljivanje.model';

@Component({
  selector: 'app-iznajmljivanje-vracanje-forma',
  standalone: true,
  imports: [MaterialModule, CommonModule, MatSelectModule, FormsModule, MatCardModule, MatDatepickerModule, ReactiveFormsModule, MatNativeDateModule],
  templateUrl: './iznajmljivanje-vracanje-forma.component.html',
  styleUrl: './iznajmljivanje-vracanje-forma.component.css'
})
export class IznajmljivanjeVracanjeFormaComponent {
  stanjeAutomobila: StanjeAutomobila = StanjeAutomobila.ISPRAVAN;
  stanjeAutomobilaOptions = Object.values(StanjeAutomobila);

  constructor(public dialogRef: MatDialogRef<IznajmljivanjeVracanjeFormaComponent>) {
  }

  onSubmit() {
    this.dialogRef.close({ stanjeAutomobila: this.stanjeAutomobila });
  }
}
