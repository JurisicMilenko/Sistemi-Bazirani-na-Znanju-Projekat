import { ComponentFixture, TestBed } from '@angular/core/testing';

import { IznajmljivanjeOtkazivanjeFormaComponent } from './iznajmljivanje-otkazivanje-forma.component';

describe('IznajmljivanjeOtkazivanjeFormaComponent', () => {
  let component: IznajmljivanjeOtkazivanjeFormaComponent;
  let fixture: ComponentFixture<IznajmljivanjeOtkazivanjeFormaComponent>;

  beforeEach(async () => {
    await TestBed.configureTestingModule({
      imports: [IznajmljivanjeOtkazivanjeFormaComponent]
    })
    .compileComponents();
    
    fixture = TestBed.createComponent(IznajmljivanjeOtkazivanjeFormaComponent);
    component = fixture.componentInstance;
    fixture.detectChanges();
  });

  it('should create', () => {
    expect(component).toBeTruthy();
  });
});
