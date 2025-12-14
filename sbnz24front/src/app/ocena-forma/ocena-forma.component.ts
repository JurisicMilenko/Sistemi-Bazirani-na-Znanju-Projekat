import { Component, Inject } from '@angular/core';
import { MaterialModule } from '../material/material.module';
import { CommonModule } from '@angular/common';
import { MatSelectModule } from '@angular/material/select';
import { FormBuilder, FormGroup, ReactiveFormsModule, Validators } from '@angular/forms';
import { MAT_DIALOG_DATA, MatDialogRef } from '@angular/material/dialog';
import { Ocena } from '../model/ocena.model';
import { AuthService } from '../auth.service';
import { OcenaService } from '../ocena.service';
import { RezervacijaKlijentFull } from '../model/rezervacijaKlijentFull.model';

@Component({
  selector: 'app-ocena-forma',
  standalone: true,
  imports: [MaterialModule, CommonModule, MatSelectModule, ReactiveFormsModule],
  templateUrl: './ocena-forma.component.html',
  styleUrl: './ocena-forma.component.css'
})
export class OcenaFormaComponent {
  public ocenaForm: FormGroup;


  constructor(@Inject(MAT_DIALOG_DATA) public rezervacija: RezervacijaKlijentFull, private ocenaService: OcenaService, private formBuilder: FormBuilder, public dialogRef: MatDialogRef<OcenaFormaComponent>) {
    this.ocenaForm = this.formBuilder.group({
      ocena: [null, [Validators.required]],
    });
  }

  onSubmit(): void {
    if (this.ocenaForm.valid) {
      const ocena: Ocena = {
        aranzmanId: this.rezervacija.aranzmanId,
        rezervacijaId: this.rezervacija.id,
        ocena: this.ocenaForm.value.ocena,
      }

      this.ocenaService.add(ocena).subscribe({
        next: _ => this.dialogRef.close(),
        error: _ => {
          alert("Već ste ocenili aranžman");

          this.dialogRef.close();
        }
    })
    }
  }
}
