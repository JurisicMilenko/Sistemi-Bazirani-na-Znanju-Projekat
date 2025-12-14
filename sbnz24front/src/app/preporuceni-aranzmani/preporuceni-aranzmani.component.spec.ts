import { ComponentFixture, TestBed } from '@angular/core/testing';

import { PreporuceniAranzmaniComponent } from './preporuceni-aranzmani.component';

describe('PreporuceniAranzmaniComponent', () => {
  let component: PreporuceniAranzmaniComponent;
  let fixture: ComponentFixture<PreporuceniAranzmaniComponent>;

  beforeEach(async () => {
    await TestBed.configureTestingModule({
      imports: [PreporuceniAranzmaniComponent]
    })
    .compileComponents();
    
    fixture = TestBed.createComponent(PreporuceniAranzmaniComponent);
    component = fixture.componentInstance;
    fixture.detectChanges();
  });

  it('should create', () => {
    expect(component).toBeTruthy();
  });
});
