import { ComponentFixture, TestBed } from '@angular/core/testing';

import { IznajmljivanjeFormaComponent } from './iznajmljivanje-forma.component';

describe('IznajmljivanjeFormaComponent', () => {
  let component: IznajmljivanjeFormaComponent;
  let fixture: ComponentFixture<IznajmljivanjeFormaComponent>;

  beforeEach(async () => {
    await TestBed.configureTestingModule({
      imports: [IznajmljivanjeFormaComponent]
    })
    .compileComponents();
    
    fixture = TestBed.createComponent(IznajmljivanjeFormaComponent);
    component = fixture.componentInstance;
    fixture.detectChanges();
  });

  it('should create', () => {
    expect(component).toBeTruthy();
  });
});
