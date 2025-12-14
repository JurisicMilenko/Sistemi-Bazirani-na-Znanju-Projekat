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

@Component({
  selector: 'app-izlet-forma',
  standalone: true,
  imports: [MaterialModule, CommonModule, MatSelectModule, ReactiveFormsModule, MatDatepickerModule, MatNativeDateModule],
  templateUrl: './izlet-forma.component.html',
  styleUrl: './izlet-forma.component.css'
})
export class IzletFormaComponent {
  izletForm: FormGroup;
  izletTipOptions = Object.values(IzletTip); // Get all IzletTip enum values
  lokacijaOptions = Object.values(Lokacija);
  

  constructor(private formBuilder: FormBuilder, public dialogRef: MatDialogRef<IzletFormaComponent>) {
    this.izletForm = this.formBuilder.group({
      naziv: ['', Validators.required],
      cena: ['', [Validators.required, Validators.min(0)]],
      lokacija: [null, Validators.required],
      tip: [null, Validators.required],
      maxOsoba: ['', [Validators.required, Validators.min(1)]],
      datum: ['', Validators.required]
    });
  }

  onSubmit(): void {
    if (this.izletForm.valid) {
      const formData: Izlet = this.izletForm.value;
      
      this.dialogRef.close(formData);
    }
  }
}
