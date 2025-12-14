import { Component, Input } from '@angular/core';
import { Izlet } from '../model/izlet.model';
import { CommonModule } from '@angular/common';

@Component({
  selector: 'app-izleti',
  standalone: true,
  imports: [CommonModule],
  templateUrl: './izleti.component.html',
  styleUrl: './izleti.component.css'
})
export class IzletiComponent {
  @Input() public izleti: Izlet[] = [];
}
