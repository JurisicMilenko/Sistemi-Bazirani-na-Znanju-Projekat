import { ComponentFixture, TestBed } from '@angular/core/testing';

import { IznajmljivanjeVracanjeFormaComponent } from './iznajmljivanje-vracanje-forma.component';

describe('IznajmljivanjeVracanjeFormaComponent', () => {
  let component: IznajmljivanjeVracanjeFormaComponent;
  let fixture: ComponentFixture<IznajmljivanjeVracanjeFormaComponent>;

  beforeEach(async () => {
    await TestBed.configureTestingModule({
      imports: [IznajmljivanjeVracanjeFormaComponent]
    })
    .compileComponents();
    
    fixture = TestBed.createComponent(IznajmljivanjeVracanjeFormaComponent);
    component = fixture.componentInstance;
    fixture.detectChanges();
  });

  it('should create', () => {
    expect(component).toBeTruthy();
  });
});
