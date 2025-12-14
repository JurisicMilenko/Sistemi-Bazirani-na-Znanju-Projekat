import { Component, inject } from '@angular/core';
import { ActivatedRoute, Router } from '@angular/router';
import { RezervacijaKlijentFull } from '../model/rezervacijaKlijentFull.model';
import { CommonModule } from '@angular/common';
import { RezervacijaService } from '../rezervacija.service';
import { IzletiComponent } from '../izleti/izleti.component';

@Component({
  selector: 'app-rezervacija-detalji',
  standalone: true,
  imports: [CommonModule, IzletiComponent],
  templateUrl: './rezervacija-detalji.component.html',
  styleUrl: './rezervacija-detalji.component.css'
})
export class RezervacijaDetaljiComponent {
  private router=inject(Router)
  
  rez:RezervacijaKlijentFull={
    id:'',
    klijentId:'',
    aranzmanId:'',
    izleti:[],
    tipRez:'',
    brojGostiju:-1,
    cenaUkupna:-1,
    cenaSaPopustom:-1,
    termin:{
      id:'',
      pocetak:new Date(),
      kraj:new Date(),
    }
  };
  constructor(private rServ: RezervacijaService, private route : ActivatedRoute){
    route.paramMap.subscribe(params=> {
      let id=params.get('id');
      rServ.getById(id!).subscribe(res=>{this.rez=res;})
    });
  }
}
