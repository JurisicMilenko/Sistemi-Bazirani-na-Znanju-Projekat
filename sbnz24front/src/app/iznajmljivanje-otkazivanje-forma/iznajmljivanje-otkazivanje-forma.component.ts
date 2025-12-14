import { Component } from '@angular/core';
import { MatDialogRef } from '@angular/material/dialog';
import { MaterialModule } from '../material/material.module';
import { CommonModule } from '@angular/common';
import { MatSelectModule } from '@angular/material/select';
import { FormsModule, ReactiveFormsModule } from '@angular/forms';
import { MatCardModule } from '@angular/material/card';
import { MatDatepickerModule } from '@angular/material/datepicker';
import { MatNativeDateModule } from '@angular/material/core';

@Component({
  selector: 'app-iznajmljivanje-otkazivanje-forma',
  standalone: true,
  imports: [MaterialModule, CommonModule, MatSelectModule, FormsModule, MatCardModule, MatDatepickerModule, ReactiveFormsModule, MatNativeDateModule],
  templateUrl: './iznajmljivanje-otkazivanje-forma.component.html',
  styleUrl: './iznajmljivanje-otkazivanje-forma.component.css'
})
export class IznajmljivanjeOtkazivanjeFormaComponent {
  razlogOtkazivanja: string = '';

  constructor(public dialogRef: MatDialogRef<IznajmljivanjeOtkazivanjeFormaComponent>) {
  }

  onSubmit() {
    if (this.razlogOtkazivanja == '') return;
    this.dialogRef.close({ razlogOtkazivanja: this.razlogOtkazivanja });
  }
}
