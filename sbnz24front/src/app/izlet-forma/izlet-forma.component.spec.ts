import { ComponentFixture, TestBed } from '@angular/core/testing';

import { IzletFormaComponent } from './izlet-forma.component';

describe('IzletFormaComponent', () => {
  let component: IzletFormaComponent;
  let fixture: ComponentFixture<IzletFormaComponent>;

  beforeEach(async () => {
    await TestBed.configureTestingModule({
      imports: [IzletFormaComponent]
    })
    .compileComponents();
    
    fixture = TestBed.createComponent(IzletFormaComponent);
    component = fixture.componentInstance;
    fixture.detectChanges();
  });

  it('should create', () => {
    expect(component).toBeTruthy();
  });
});
