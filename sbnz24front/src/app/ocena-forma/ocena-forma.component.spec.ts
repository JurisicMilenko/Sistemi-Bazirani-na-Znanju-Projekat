import { ComponentFixture, TestBed } from '@angular/core/testing';

import { OcenaFormaComponent } from './ocena-forma.component';

describe('OcenaFormaComponent', () => {
  let component: OcenaFormaComponent;
  let fixture: ComponentFixture<OcenaFormaComponent>;

  beforeEach(async () => {
    await TestBed.configureTestingModule({
      imports: [OcenaFormaComponent]
    })
    .compileComponents();
    
    fixture = TestBed.createComponent(OcenaFormaComponent);
    component = fixture.componentInstance;
    fixture.detectChanges();
  });

  it('should create', () => {
    expect(component).toBeTruthy();
  });
});
