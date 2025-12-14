import { ComponentFixture, TestBed } from '@angular/core/testing';

import { ObjavaCreationComponent } from './objava-napravi.component';

describe('RegistrationComponent', () => {
  let component: ObjavaCreationComponent;
  let fixture: ComponentFixture<ObjavaCreationComponent>;

  beforeEach(async () => {
    await TestBed.configureTestingModule({
      imports: [ObjavaCreationComponent]
    })
    .compileComponents();
    
    fixture = TestBed.createComponent(ObjavaCreationComponent);
    component = fixture.componentInstance;
    fixture.detectChanges();
  });

  it('should create', () => {
    expect(component).toBeTruthy();
  });
});
